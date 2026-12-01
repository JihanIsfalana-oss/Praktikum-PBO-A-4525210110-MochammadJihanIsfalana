package shop.inahuy.customer.adapter.persistence;

import java.util.Optional;
import org.springframework.stereotype.Repository;
import shop.inahuy.customer.domain.ReadingTrial;
import shop.inahuy.customer.domain.ReadingTrialRepository;

@Repository
public class JpaReadingTrialRepository implements ReadingTrialRepository {

    private final SpringDataReadingTrialRepository delegate;

    public JpaReadingTrialRepository(SpringDataReadingTrialRepository delegate) {
        this.delegate = delegate;
    }

    @Override
    public Optional<ReadingTrial> findByCustomerIdAndProductId(Long customerId, Long productId) {
        return delegate.findByCustomerIdAndProductId(customerId, productId);
    }

    @Override
    public ReadingTrial save(ReadingTrial trial) {
        return delegate.save(trial);
    }
}