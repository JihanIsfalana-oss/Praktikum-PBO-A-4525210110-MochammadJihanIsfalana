package shop.inahuy.admin.exception;

public class OrderStatusConflictException extends RuntimeException {

    private final long orderId;

    public OrderStatusConflictException(Long orderId, String requestedStatus) {
        super("[Not Change] Pesanan " + orderId + "tidak dapat diubah ke status " + requestedStatus);
        this.orderId = orderId;
    }

    public Long getOrderId() {
        return orderId;
    }
}