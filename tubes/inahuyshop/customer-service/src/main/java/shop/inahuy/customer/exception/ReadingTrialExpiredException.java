package shop.inahuy.customer.exception;

import java.time.Instant;

public class ReadingTrialExpiredException extends RuntimeException {

    private final Long customerId;
    private final Long productId;
    private final Instant expiredAt;

    public ReadingTrialExpiredException(Long customerId, Long productId, Instant expiredAt) {
        super("Masa trial membaca produk " + productId + " sudah berakhir pada " + expiredAt);
        this.customerId = customerId;
        this.productId = productId;
        this.expiredAt = expiredAt;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public Long getProductId() {
        return productId;
    }

    public Instant getExpiredAt() {
        return expiredAt;
    }
}