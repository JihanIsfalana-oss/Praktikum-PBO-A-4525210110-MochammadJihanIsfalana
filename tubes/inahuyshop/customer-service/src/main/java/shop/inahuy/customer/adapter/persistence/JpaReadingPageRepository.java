package shop.inahuy.customer.adapter.persistence;

import java.util.Optional;
import org.springframework.stereotype.Repository;
import shop.inahuy.customer.domain.ReadingPage;
import shop.inahuy.customer.domain.ReadingPageRepository;

@Repository
public class JpaReadingPageRepository implements ReadingPageRepository {

    private final SpringDataReadingPageRepository delegate;

    public JpaReadingPageRepository(SpringDataReadingPageRepository delegate) {
        this.delegate = delegate;
    }

    @Override
    public Optional<ReadingPage> findByProductIdAndPageNumber(Long productId, int pageNumber) {
        return delegate.findByProductIdAndPageNumber(productId, pageNumber);
    }
}