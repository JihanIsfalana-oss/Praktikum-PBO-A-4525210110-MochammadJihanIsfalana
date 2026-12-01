package shop.inahuy.customer.adapter.web;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import shop.inahuy.customer.domain.Cart;
import shop.inahuy.customer.domain.Customer;
import shop.inahuy.customer.domain.Order;
import shop.inahuy.customer.domain.OrderItem;

public final class ViewModels {

    private ViewModels() {
    }

    public record ItemView(Long productId, String name, BigDecimal unitPrice, String deliveryType) {
    }

    public record CartView(Long customerId, List<ItemView> items, BigDecimal subtotal) {

        public static CartView from(Cart cart) {
            List<ItemView> items = cart.getItems().stream()
                    .map(i -> new ItemView(i.getProductId(), i.getName(), i.getUnitPrice(), i.getDeliveryType()))
                    .toList();
            return new CartView(cart.getCustomerId(), items, cart.subtotal());
        }
    }

    public record OrderView(Long id, Long customerId, String status, String voucherCode,
                            BigDecimal subtotal, BigDecimal discountAmount, BigDecimal total,
                            List<ItemView> items) {

        public static OrderView from(Order order) {
            List<ItemView> items = order.getItems().stream()
                    .map(ViewModels::item)
                    .toList();
            return new OrderView(order.getId(), order.getCustomerId(), order.getStatus().name(),
                    order.getVoucherCode(), order.getSubtotal(), order.getDiscountAmount(),
                    order.total(), items);
        }
    }

    public record OrderSummaryView(Long id, Long customerId, String status, BigDecimal total) {

        public static OrderSummaryView from(Order order) {
            return new OrderSummaryView(order.getId(), order.getCustomerId(),
                    order.getStatus().name(), order.total());
        }
    }

    public record CustomerView(Long id, String name, String email, Instant membershipValidUntil) {

        public static CustomerView from(Customer customer) {
            return new CustomerView(customer.getId(), customer.getName(), customer.getEmail(),
                    customer.getMembershipValidUntil());
        }
    }

    static ItemView item(OrderItem i) {
        return new ItemView(i.getProductId(), i.getName(), i.getUnitPrice(), i.getDeliveryType());
    }
}