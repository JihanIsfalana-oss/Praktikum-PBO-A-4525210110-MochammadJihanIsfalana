package shop.inahuy.customer.adapter.web;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import shop.inahuy.customer.adapter.web.ApiRequests.CheckoutRequest;
import shop.inahuy.customer.adapter.web.ApiRequests.PayRequest;
import shop.inahuy.customer.adapter.web.ViewModels.OrderView;
import shop.inahuy.customer.application.OrderService;

@RestController
@RequestMapping("/api/customers/{customerId}/orders")
public class OrderController {

    private final OrderService orders;

    public OrderController(OrderService orders) {
        this.orders = orders;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderView checkout(@PathVariable Long customerId,
                              @RequestBody(required = false) CheckoutRequest request) {
        String voucher = request == null ? null : request.voucherCode();
        return OrderView.from(orders.checkout(customerId, voucher));
    }

    @GetMapping
    public List<OrderView> list(@PathVariable Long customerId) {
        return orders.listForCustomer(customerId).stream()
                .map(OrderView::from)
                .toList();
    }

    @GetMapping("/{orderId}")
    public OrderView get(@PathVariable Long customerId, @PathVariable Long orderId) {
        return OrderView.from(orders.getOwned(customerId, orderId));
    }

    @PostMapping("/{orderId}/pay")
    public OrderView pay(@PathVariable Long customerId, @PathVariable Long orderId,
                         @Valid @RequestBody PayRequest request) {
        return OrderView.from(orders.pay(customerId, orderId, request.method()));
    }
}