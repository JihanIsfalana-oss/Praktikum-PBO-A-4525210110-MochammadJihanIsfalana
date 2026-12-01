package shop.inahuy.customer.exception;

import java.math.BigDecimal;

public class PaymentFailedException extends RuntimeException {

    private final Long orderId;
    private final BigDecimal amount;

    public PaymentFailedException(Long orderId, BigDecimal amount) {
        super("Pembayaran gagal untuk pesanan " + orderId + " sebesar " + amount);
        this.orderId = orderId;
        this.amount = amount;
    }

    public Long getOrderId() {
        return orderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}