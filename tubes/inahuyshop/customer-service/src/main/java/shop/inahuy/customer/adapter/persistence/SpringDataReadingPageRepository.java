package shop.inahuy.customer.adapter.persistence;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import shop.inahuy.customer.domain.ReadingPage;

interface SpringDataReadingPageRepository extends JpaRepository<ReadingPage, Long> {

    Optional<ReadingPage> findByProductIdAndPageNumber(Long productId, int pageNumber);
}