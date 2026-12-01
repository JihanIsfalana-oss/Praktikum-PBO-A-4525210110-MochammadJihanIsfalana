package shop.inahuy.customer.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class OrderStatusTest {

    @Test
    void paidOrderCannotBeCancelled() {
        assertFalse(OrderStatus.PAID.canTransitionTo(OrderStatus.CANCELLED));
    }

    @Test
    void pendingOrderCanBePaidOrCancelled() {
        assertTrue(OrderStatus.PENDING_PAYMENT.canTransitionTo(OrderStatus.PAID));
        assertTrue(OrderStatus.PENDING_PAYMENT.canTransitionTo(OrderStatus.CANCELLED));
    }

    @Test
    void paidOrderCanOnlyBeFulfilled() {
        assertTrue(OrderStatus.PAID.canTransitionTo(OrderStatus.FULFILLED));
        assertFalse(OrderStatus.PAID.canTransitionTo(OrderStatus.PENDING_PAYMENT));
    }
}