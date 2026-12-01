package shop.inahuy.customer.domain;

import jakarta.persistence.*;
import java.time.Duration;
import java.time.Instant;

@Entity
@Table(name = "reading_trials")
public class ReadingTrial {

    static final Duration TRIAL_LENGTH = Duration.ofDays(3);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "started_at", nullable = false)
    private Instant startedAt;

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

    protected ReadingTrial() {
    }

    public ReadingTrial(Long customerId, Long productId, Instant startedAt) {
        this.customerId = customerId;
        this.productId = productId;
        this.startedAt = startedAt;
        this.expiresAt = startedAt.plus(TRIAL_LENGTH);
    }

    public boolean isActiveAt(Instant now) {
        return now.isBefore(expiresAt);
    }

    public Long getCustomerId() {
        return customerId;
    }

    public Long getProductId() {
        return productId;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }
}