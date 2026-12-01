package shop.inahuy.customer.adapter.persistence;

import java.util.Optional;
import org.springframework.stereotype.Repository;
import shop.inahuy.customer.domain.Cart;
import shop.inahuy.customer.domain.CartRepository;

@Repository
public class JpaCartRepository implements CartRepository {

    private final SpringDataCartRepository delegate;

    public JpaCartRepository(SpringDataCartRepository delegate) {
        this.delegate = delegate;
    }

    @Override
    public Optional<Cart> findByCustomerId(Long customerId) {
        return delegate.findByCustomerId(customerId);
    }

    @Override
    public Cart save(Cart cart) {
        return delegate.save(cart);
    }
}