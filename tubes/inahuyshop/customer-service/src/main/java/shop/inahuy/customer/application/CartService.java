package shop.inahuy.customer.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shop.inahuy.customer.domain.Cart;
import shop.inahuy.customer.domain.CartRepository;

@Service
public class CartService {

    private final CartRepository carts;
    private final CatalogClient catalog;

    public CartService(CartRepository carts, CatalogClient catalog) {
        this.carts = carts;
        this.catalog = catalog;
    }

    public Cart get(Long customerId) {
        return carts.findByCustomerId(customerId).orElseGet(() -> new Cart(customerId));
    }

    @Transactional
    public Cart addItem(Long customerId, Long productId) {
        ProductSnapshot product = catalog.fetchProduct(productId);
        Cart cart = get(customerId);
        cart.addItem(product.id(), product.name(), product.price(), product.purchasable(), product.deliveryType());
        return carts.save(cart);
    }
}