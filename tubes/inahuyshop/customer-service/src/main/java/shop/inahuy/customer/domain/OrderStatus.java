package shop.inahuy.customer.domain;

public enum OrderStatus {
    PENDING_PAYMENT,
    PAID,
    FAILED,
    CANCELLED,
    FULFILLED;

    public boolean canTransitionTo(OrderStatus next) {
        return switch (this) {
            case PENDING_PAYMENT -> next == PAID || next == FAILED || next == CANCELLED;
            case FAILED -> next == PENDING_PAYMENT;
            case PAID -> next == FULFILLED;
            case CANCELLED, FULFILLED -> false;
        };
    }
}