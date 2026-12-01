package shop.inahuy.customer.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import shop.inahuy.customer.exception.ProductNotActiveException;

@Entity
@Table(name = "carts")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_id", nullable = false, unique = true)
    private Long customerId;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();

    protected Cart() {
    }

    public Cart(Long customerId) {
        this.customerId = customerId;
    }

    public void addItem(Long productId, String name, BigDecimal price, boolean purchasable, String deliveryType) {
        if (!purchasable) {
            throw new ProductNotActiveException(productId);
        }
        items.add(new CartItem(this, productId, name, price, deliveryType));
    }

    public void clear() {
        items.clear();
    }

    public BigDecimal subtotal() {
        return items.stream()
                .map(CartItem::getUnitPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public List<CartItem> getItems() {
        return List.copyOf(items);
    }
}