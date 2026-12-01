package shop.inahuy.customer.adapter.persistence;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import shop.inahuy.customer.domain.ReadingTrial;

interface SpringDataReadingTrialRepository extends JpaRepository<ReadingTrial, Long> {

    Optional<ReadingTrial> findByCustomerIdAndProductId(Long customerId, Long productId);
}