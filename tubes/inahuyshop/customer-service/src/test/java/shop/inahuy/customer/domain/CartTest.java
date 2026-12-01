package shop.inahuy.customer.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import shop.inahuy.customer.exception.ProductNotActiveException;

class CartTest {

    @Test
    void inactiveProductIsRejected() {
        Cart cart = new Cart(1L);
        assertThrows(ProductNotActiveException.class,
                () -> cart.addItem(9L, "Lama", new BigDecimal("1000"), false, "PDF_READ"));
        assertTrue(cart.getItems().isEmpty());
    }

    @Test
    void subtotalSumsItems() {
        Cart cart = new Cart(1L);
        cart.addItem(1L, "A", new BigDecimal("75000"), true, "PDF_READ");
        cart.addItem(2L, "B", new BigDecimal("60000"), true, "PDF_READ");
        assertEquals(0, new BigDecimal("135000").compareTo(cart.subtotal()));
    }
}