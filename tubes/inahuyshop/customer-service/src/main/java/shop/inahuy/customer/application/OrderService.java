package shop.inahuy.customer.application;

import java.math.BigDecimal;
import java.time.Clock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shop.inahuy.customer.domain.Cart;
import shop.inahuy.customer.domain.CartItem;
import shop.inahuy.customer.domain.CartRepository;
import shop.inahuy.customer.domain.Customer;
import shop.inahuy.customer.domain.CustomerRepository;
import shop.inahuy.customer.domain.DiscountPolicy;
import shop.inahuy.customer.domain.DiscountResolver;
import shop.inahuy.customer.domain.MembershipDiscount;
import shop.inahuy.customer.domain.Order;
import shop.inahuy.customer.domain.OrderRepository;
import shop.inahuy.customer.domain.OrderStatus;
import shop.inahuy.customer.domain.PaymentProcessor;
import shop.inahuy.customer.domain.VoucherDiscount;
import shop.inahuy.customer.exception.CustomerNotFoundException;
import shop.inahuy.customer.exception.OrderNotFoundException;
import shop.inahuy.customer.exception.PaymentFailedException;
import shop.inahuy.customer.exception.ProductNotActiveException;

@Service
public class OrderService {

    private final OrderRepository orders;
    private final CartRepository carts;
    private final CustomerRepository customers;
    private final CatalogClient catalog;
    private final List<PaymentProcessor> processors;
    private final Clock clock;

    public OrderService(OrderRepository orders, CartRepository carts, CustomerRepository customers,
                        CatalogClient catalog, List<PaymentProcessor> processors, Clock clock) {
        this.orders = orders;
        this.carts = carts;
        this.customers = customers;
        this.catalog = catalog;
        this.processors = processors;
        this.clock = clock;
    }

    @Transactional
    public Order checkout(Long customerId, String voucherCode) {
        customers.findById(customerId).orElseThrow(() -> new CustomerNotFoundException(customerId));
        Cart cart = carts.findByCustomerId(customerId)
                .orElseThrow(() -> new IllegalStateException("Keranjang kosong"));
        if (cart.getItems().isEmpty()) {
            throw new IllegalStateException("Keranjang kosong");
        }

        Order order = new Order(customerId);
        for (CartItem item : cart.getItems()) {
            ProductSnapshot current = catalog.fetchProduct(item.getProductId());
            if (!current.purchasable()) {
                throw new ProductNotActiveException(item.getProductId());
            }
            order.addItem(current.id(), current.name(), current.price(), current.deliveryType());
        }

        List<DiscountPolicy> policies = new ArrayList<>();
        if (voucherCode != null && !voucherCode.isBlank()) {
            VoucherSnapshot voucher = catalog.fetchVoucher(voucherCode);
            policies.add(new VoucherDiscount(voucher.code(), voucher.type(), voucher.discountValue()));
        }

        Customer customer = customers.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException(customerId));
        int memberPercent = customer.membershipDiscountPercentAt(clock.instant());
        if (memberPercent > 0) {
            policies.add(new MembershipDiscount(memberPercent));
        }

        Optional<DiscountPolicy> chosen = DiscountResolver.best(order.getSubtotal(), policies);
        chosen.ifPresent(policy -> order.applyDiscount(
                "MEMBERSHIP".equals(policy.name()) ? null : policy.name(),
                policy.discountFor(order.getSubtotal())));

        cart.clear();
        carts.save(cart);
        return orders.save(order);
    }

    @Transactional
    public Order pay(Long customerId, Long orderId, String method) {
        Order order = getOwned(customerId, orderId);

        if (order.getStatus() != OrderStatus.PENDING_PAYMENT) {
            throw new IllegalStateException("Pesanan tidak dapat dibayar pada status " + order.getStatus());
        }

        PaymentProcessor processor = processors.stream()
                .filter(p -> p.code().equals(method))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Metode pembayaran tidak dikenal: " + method));

        if (order.getVoucherCode() != null) {
            catalog.fetchVoucher(order.getVoucherCode());
        }
        if (!processor.charge(orderId, order.total())) {
            throw new PaymentFailedException(orderId, order.total());
        }
        if (order.getVoucherCode() != null) {
            catalog.redeemVoucher(order.getVoucherCode());
        }

        order.markPaid();
        return orders.save(order);
    }

    public Order getOwned(Long customerId, Long orderId) {
        return orders.findById(orderId)
                .filter(o -> o.getCustomerId().equals(customerId))
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    public List<Order> listForCustomer(Long customerId) {
        return orders.findByCustomerId(customerId);
    }

    public List<Order> listAll() {
        return orders.findAll();
    }

    @Transactional
    public Order changeStatus(Long orderId, OrderStatus next) {
        Order order = orders.findById(orderId).orElseThrow(() -> new OrderNotFoundException(orderId));
        order.changeStatus(next);
        return orders.save(order);
    }

    public Map<String, Long> countByStatus() {
        return orders.findAll().stream()
                .collect(Collectors.groupingBy(o -> o.getStatus().name(), Collectors.counting()));
    }

    public BigDecimal paidRevenue() {
        return orders.findAll().stream()
                .filter(o -> o.getStatus() == OrderStatus.PAID || o.getStatus() == OrderStatus.FULFILLED)
                .map(Order::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public long activeMembers() {
        return customers.findAll().stream()
                .filter(c -> c.membershipDiscountPercentAt(clock.instant()) > 0)
                .count();
    }
}