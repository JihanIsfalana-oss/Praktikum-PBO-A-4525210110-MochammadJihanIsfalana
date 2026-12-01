package shop.inahuy.customer.domain;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository {
    Optional<Customer> findById(Long id);
    List<Customer> findAll();
    Customer save(Customer customer);
}