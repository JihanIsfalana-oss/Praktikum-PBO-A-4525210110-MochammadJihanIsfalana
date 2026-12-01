package shop.inahuy.customer.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "cart_items")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id")
    private Cart cart;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(nullable = false)
    private String name;

    @Column(name = "unit_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "delivery_type", nullable = false)
    private String deliveryType;

    protected CartItem() {
    }

    CartItem(Cart cart, Long productId, String name, BigDecimal unitPrice, String deliveryType) {
        this.cart = cart;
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