package shop.inahuy.customer.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(nullable = false)
    private String name;

    @Column(name = "unit_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "delivery_type", nullable = false)
    private String deliveryType;

    protected OrderItem() {
    }

    OrderItem(Order order, Long productId, String name, BigDecimal unitPrice, String deliveryType) {
        this.order = order;
        this.productId = productId;
        this.name = name;
        this.unitPrice = unitPrice;
        this.deliveryType = deliveryType;
    }

    public Long getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public String getDeliveryType() {
        return deliveryType;
    }
}