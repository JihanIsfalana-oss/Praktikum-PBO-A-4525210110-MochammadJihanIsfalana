package shop.inahuy.customer.adapter.web;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import shop.inahuy.customer.adapter.web.ApiRequests.StatusRequest;
import shop.inahuy.customer.adapter.web.ViewModels.OrderSummaryView;
import shop.inahuy.customer.application.OrderService;
import shop.inahuy.customer.domain.OrderStatus;

@RestController
@RequestMapping("/api/internal/orders")
public class InternalOrderController {

    public record SummaryView(Map<String, Long> ordersByStatus, BigDecimal paidRevenue, long activeMembers) {
    }

    private final OrderService orders;

    public InternalOrderController(OrderService orders) {
        this.orders = orders;
    }

    @GetMapping("/summary")
    public SummaryView summary() {
        return new SummaryView(orders.countByStatus(), orders.paidRevenue(), orders.activeMembers());
    }

    @GetMapping
    public List<OrderSummaryView> all() {
        return orders.listAll().stream()
                .map(OrderSummaryView::from)
                .toList();
    }

    @PatchMapping("/{orderId}/status")
    public OrderSummaryView changeStatus(@PathVariable Long orderId, @RequestBody StatusRequest request) {
        return OrderSummaryView.from(orders.changeStatus(orderId, OrderStatus.valueOf(request.status())));
    }
}