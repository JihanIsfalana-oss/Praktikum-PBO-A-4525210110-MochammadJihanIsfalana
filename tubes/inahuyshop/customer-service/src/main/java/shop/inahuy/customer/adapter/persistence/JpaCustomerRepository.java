package shop.inahuy.customer.adapter.persistence;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import shop.inahuy.customer.domain.Customer;
import shop.inahuy.customer.domain.CustomerRepository;

@Repository
public class JpaCustomerRepository implements CustomerRepository {

    private final SpringDataCustomerRepository delegate;

    public JpaCustomerRepository(SpringDataCustomerRepository delegate) {
        this.delegate = delegate;
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return delegate.findById(id);
    }

    @Override
    public List<Customer> findAll() {
        return delegate.findAll();
    }

    @Override
    public Customer save(Customer customer) {
        return delegate.save(customer);
    }
}