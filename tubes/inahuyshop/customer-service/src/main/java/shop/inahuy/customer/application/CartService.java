package shop.inahuy.customer.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shop.inahuy.customer.domain.Cart;
import shop.inahuy.customer.domain.CartRepository;
import shop.inahuy.customer.domain.CustomerRepository;
import shop.inahuy.customer.exception.CustomerNotFoundException;

@Service
public class CartService {

    private final CartRepository carts;
    private final CatalogClient catalog;
    private final CustomerRepository customers;

    public CartService(CartRepository carts, CatalogClient catalog, CustomerRepository customers) {
        this.carts = carts;
        this.catalog = catalog;
        this.customers = customers;
    }

    public Cart get(Long customerId) {
        ensureCustomerExists(customerId);
        return carts.findByCustomerId(customerId).orElseGet(() -> new Cart(customerId));
    }

    @Transactional
    public Cart addItem(Long customerId, Long productId) {
        ensureCustomerExists(customerId);
        ProductSnapshot product = catalog.fetchProduct(productId);
        Cart cart = get(customerId);
        cart.addItem(product.id(), product.name(), product.price(), product.purchasable(), product.deliveryType());
        return carts.save(cart);
    }

    private void ensureCustomerExists(Long customerId) {
        customers.findById(customerId).orElseThrow(() -> new CustomerNotFoundException(customerId));
    }
}