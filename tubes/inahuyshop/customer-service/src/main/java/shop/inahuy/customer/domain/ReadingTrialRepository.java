package shop.inahuy.customer.domain;

import java.util.Optional;

public interface ReadingTrialRepository {
    Optional<ReadingTrial> findByCustomerIdAndProductId(Long customerId, Long productId);
    ReadingTrial save(ReadingTrial trial);
}