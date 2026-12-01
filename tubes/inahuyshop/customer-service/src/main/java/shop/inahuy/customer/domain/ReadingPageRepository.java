package shop.inahuy.customer.domain;

import java.util.Optional;

public interface ReadingPageRepository {
    Optional<ReadingPage> findByProductIdAndPageNumber(Long productId, int pageNumber);
}