package shop.inahuy.customer.domain;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class EWalletPayment implements PaymentProcessor {

    @Override
    public String code() {
        return "EWALLET";
    }

    @Override
    public boolean charge(Long orderId, BigDecimal amount) {
        return amount.signum() > 0;
    }
}