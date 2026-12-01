package shop.inahuy.customer.application;

import java.math.BigDecimal;

public record PlanSnapshot(Long id, String name, BigDecimal price, int durationDays, int discountPercent) {
}