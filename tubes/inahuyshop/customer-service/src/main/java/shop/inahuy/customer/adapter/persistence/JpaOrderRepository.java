package shop.inahuy.customer.adapter.persistence;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import shop.inahuy.customer.domain.Order;
import shop.inahuy.customer.domain.OrderRepository;

@Repository
public class JpaOrderRepository implements OrderRepository {

    private final SpringDataOrderRepository delegate;

    public JpaOrderRepository(SpringDataOrderRepository delegate) {
        this.delegate = delegate;
    }

    @Override
    public Optional<Order> findById(Long id) {
        return delegate.findById(id);
    }

    @Override
    public List<Order> findByCustomerId(Long customerId) {
        return delegate.findByCustomerId(customerId);
    }

    @Override
    public List<Order> findAll() {
        return delegate.findAll();
    }

    @Override
    public Order save(Order order) {
        return delegate.save(order);
    }
}