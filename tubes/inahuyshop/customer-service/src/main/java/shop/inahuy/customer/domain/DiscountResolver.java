package shop.inahuy.customer.domain;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public final class DiscountResolver {

    private DiscountResolver() {
    }

    public static Optional<DiscountPolicy> best(BigDecimal subtotal, List<DiscountPolicy> policies) {
        return policies.stream()
                .max(Comparator.comparing((DiscountPolicy policy) -> policy.discountFor(subtotal)));
    }
}