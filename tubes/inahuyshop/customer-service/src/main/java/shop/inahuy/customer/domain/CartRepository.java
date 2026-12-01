package shop.inahuy.customer.domain;

import java.util.Optional;

public interface CartRepository {
    Optional<Cart> findByCustomerId(Long customerId);
    Cart save(Cart cart);
}