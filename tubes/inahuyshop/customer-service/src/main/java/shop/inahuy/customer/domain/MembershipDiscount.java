package shop.inahuy.customer.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class MembershipDiscount implements DiscountPolicy {

    private final int percent;

    public MembershipDiscount(int percent) {
        this.percent = percent;
    }

    @Override
    public String name() {
        return "MEMBERSHIP";
    }

    @Override
    public BigDecimal discountFor(BigDecimal subtotal) {
        return subtotal
                .multiply(BigDecimal.valueOf(percent))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }
}