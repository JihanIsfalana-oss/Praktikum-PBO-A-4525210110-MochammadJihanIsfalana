package shop.inahuy.customer.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class OrderTest {

    @Test
    void totalIsSubtotalMinusDiscount() {
        Order order = new Order(1L);
        order.addItem(1L, "A", new BigDecimal("75000"), "PDF_READ");
        order.addItem(2L, "B", new BigDecimal("60000"), "DOWNLOAD_ZIP");
        order.applyDiscount("DISKON10", new BigDecimal("13500"));
        assertEquals(0, new BigDecimal("121500").compareTo(order.total()));
    }

    @Test
    void secondPaymentIsRejected() {
        Order order = new Order(1L);
        order.addItem(1L, "A", new BigDecimal("75000"), "PDF_READ");
        order.markPaid();
        assertThrows(IllegalStateException.class, order::markPaid);
        assertEquals(OrderStatus.PAID, order.getStatus());
    }
}