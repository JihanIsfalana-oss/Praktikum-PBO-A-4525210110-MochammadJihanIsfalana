package shop.inahuy.customer.domain;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class BankTransferPayment implements PaymentProcessor {

    @Override
    public String code() {
        return "BANK_TRANSFER";
    }

    @Override
    public boolean charge(Long orderId, BigDecimal amount) {
        return amount.signum() > 0;
    }
}