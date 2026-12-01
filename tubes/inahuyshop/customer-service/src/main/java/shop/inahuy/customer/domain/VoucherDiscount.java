package shop.inahuy.customer.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class VoucherDiscount implements DiscountPolicy {

    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    private final String code;
    private final String type;
    private final BigDecimal value;

    public VoucherDiscount(String code, String type, BigDecimal value) {
        this.code = code;
        this.type = type;
        this.value = value;
    }

    @Override
    public String name() {
        return code;
    }

    @Override
    public BigDecimal discountFor(BigDecimal subtotal) {
        BigDecimal raw = "PERCENT".equals(type)
                ? subtotal.multiply(value).divide(HUNDRED, 2, RoundingMode.HALF_UP)
                : value;
        return raw.max(BigDecimal.ZERO).min(subtotal);
    }
}