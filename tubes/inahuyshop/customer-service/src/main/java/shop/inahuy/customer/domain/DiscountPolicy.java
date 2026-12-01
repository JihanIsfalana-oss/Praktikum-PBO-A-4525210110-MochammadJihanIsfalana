package shop.inahuy.customer.domain;

import java.math.BigDecimal;

public interface DiscountPolicy {

    String name();

    BigDecimal discountFor(BigDecimal subtotal);
}