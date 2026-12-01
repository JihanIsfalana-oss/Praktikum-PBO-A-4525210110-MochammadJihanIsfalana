package shop.inahuy.customer.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    @Column(name = "voucher_code")
    private String voucherCode;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;

    @Column(name = "discount_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal discountAmount;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    protected Order() {
    }

    public Order(Long customerId) {
        this.customerId = customerId;
        this.status = OrderStatus.PENDING_PAYMENT;
        this.subtotal = BigDecimal.ZERO;
        this.discountAmount = BigDecimal.ZERO;
    }

    public void addItem(Long productId, String name, BigDecimal unitPrice, String deliveryType) {
        items.add(new OrderItem(this, productId, name, unitPrice, deliveryType));
        this.subtotal = this.subtotal.add(unitPrice);
    }

    public void applyDiscount(String voucherCode, BigDecimal discount) {
        this.voucherCode = voucherCode;
        this.discountAmount = discount;
    }

    public BigDecimal total() {
        return subtotal.subtract(discountAmount).max(BigDecimal.ZERO);
    }

    public void markPaid() {
        changeStatus(OrderStatus.PAID);
    }

    public void markFailed() {
        changeStatus(OrderStatus.FAILED);
    }

    public void changeStatus(OrderStatus next) {
        if (!status.canTransitionTo(next)) {
            throw new IllegalStateException("Transisi status tidak valid: " + status + " ke " + next);
        }
        this.status = next;
    }

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getVoucherCode() {
        return voucherCode;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }
}