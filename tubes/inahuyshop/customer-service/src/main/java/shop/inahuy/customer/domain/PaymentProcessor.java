package shop.inahuy.customer.domain;

import java.math.BigDecimal;

public interface PaymentProcessor {

    String code();

    boolean charge(Long orderId, BigDecimal amount);
}