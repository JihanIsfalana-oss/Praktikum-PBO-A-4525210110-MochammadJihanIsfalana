package shop.inahuy.customer.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class DiscountResolverTest {

    private static final BigDecimal SUBTOTAL = new BigDecimal("100000");

    @Test
    void largerVoucherWinsOverMembership() {
        DiscountPolicy voucher = new VoucherDiscount("TETAP10K", "FIXED", new BigDecimal("10000"));
        DiscountPolicy membership = new MembershipDiscount(5);
        DiscountPolicy chosen = DiscountResolver.best(SUBTOTAL, List.of(voucher, membership)).orElseThrow();
        assertEquals("TETAP10K", chosen.name());
    }

    @Test
    void largerMembershipWinsOverVoucher() {
        DiscountPolicy voucher = new VoucherDiscount("DISKON5", "PERCENT", new BigDecimal("5"));
        DiscountPolicy membership = new MembershipDiscount(15);
        DiscountPolicy chosen = DiscountResolver.best(SUBTOTAL, List.of(voucher, membership)).orElseThrow();
        assertEquals("MEMBERSHIP", chosen.name());
        assertEquals(0, new BigDecimal("15000.00").compareTo(chosen.discountFor(SUBTOTAL)));
    }

    @Test
    void noPoliciesMeansNoDiscount() {
        assertTrue(DiscountResolver.best(SUBTOTAL, List.of()).isEmpty());
    }
}