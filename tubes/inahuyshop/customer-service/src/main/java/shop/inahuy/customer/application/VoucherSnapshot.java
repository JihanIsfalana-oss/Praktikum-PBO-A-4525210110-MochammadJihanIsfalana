package shop.inahuy.customer.application;

import java.math.BigDecimal;
import java.time.Instant;

public record VoucherSnapshot(String code, String type, BigDecimal discountValue,
                              Instant validUntil, int quota, int usedCount) {
}