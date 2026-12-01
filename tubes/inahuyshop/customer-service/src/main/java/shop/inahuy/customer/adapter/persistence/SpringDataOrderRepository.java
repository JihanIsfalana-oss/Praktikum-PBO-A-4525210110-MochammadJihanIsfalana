package shop.inahuy.customer.adapter.persistence;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import shop.inahuy.customer.domain.Order;

interface SpringDataOrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByCustomerId(Long customerId);
}