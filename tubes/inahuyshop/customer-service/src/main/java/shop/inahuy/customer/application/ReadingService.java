package shop.inahuy.customer.application;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shop.inahuy.customer.domain.CustomerRepository;
import shop.inahuy.customer.domain.Order;
import shop.inahuy.customer.domain.OrderRepository;
import shop.inahuy.customer.domain.OrderStatus;
import shop.inahuy.customer.domain.ReadingPage;
import shop.inahuy.customer.domain.ReadingPageRepository;
import shop.inahuy.customer.domain.ReadingTrial;
import shop.inahuy.customer.domain.ReadingTrialRepository;
import shop.inahuy.customer.exception.CustomerNotFoundException;
import shop.inahuy.customer.exception.ReadingTrialExpiredException;

@Service
public class ReadingService {

    private final ReadingTrialRepository trials;
    private final ReadingPageRepository pages;
    private final OrderRepository orders;
    private final CustomerRepository customers;
    private final CatalogClient catalog;
    private final Clock clock;

    public ReadingService(ReadingTrialRepository trials, ReadingPageRepository pages, OrderRepository orders,
                          CustomerRepository customers, CatalogClient catalog, Clock clock) {
        this.trials = trials;
        this.pages = pages;
        this.orders = orders;
        this.customers = customers;
        this.catalog = catalog;
        this.clock = clock;
    }

    @Transactional
    public ReadingPage readPage(Long customerId, Long productId, int pageNumber) {
        customers.findById(customerId).orElseThrow(() -> new CustomerNotFoundException(customerId));

        ProductSnapshot product = catalog.fetchProduct(productId);
        if (!"PDF_READ".equals(product.deliveryType())) {
            throw new IllegalArgumentException("Produk " + productId + " bukan ebook yang dapat dibaca");
        }

        Instant now = clock.instant();
        if (!hasPurchased(customerId, productId)) {
            ReadingTrial trial = trials.findByCustomerIdAndProductId(customerId, productId)
                    .orElseGet(() -> trials.save(new ReadingTrial(customerId, productId, now)));
            if (!trial.isActiveAt(now)) {
                throw new ReadingTrialExpiredException(customerId, productId, trial.getExpiresAt());
            }
        }

        return pages.findByProductIdAndPageNumber(productId, pageNumber)
                .orElseThrow(() -> new IllegalArgumentException("Halaman " + pageNumber + " tidak ditemukan"));
    }

    private boolean hasPurchased(Long customerId, Long productId) {
        List<Order> customerOrders = orders.findByCustomerId(customerId);
        return customerOrders.stream()
                .filter(o -> o.getStatus() == OrderStatus.PAID || o.getStatus() == OrderStatus.FULFILLED)
                .flatMap(o -> o.getItems().stream())
                .anyMatch(item -> item.getProductId().equals(productId));
    }
}