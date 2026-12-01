package shop.inahuy.customer.adapter.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import shop.inahuy.customer.domain.Customer;

interface SpringDataCustomerRepository extends JpaRepository<Customer, Long> {
}