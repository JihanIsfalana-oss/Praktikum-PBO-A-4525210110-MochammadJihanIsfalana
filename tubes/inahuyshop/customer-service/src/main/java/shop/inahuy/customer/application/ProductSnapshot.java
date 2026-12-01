package shop.inahuy.customer.application;

import java.math.BigDecimal;

public record ProductSnapshot(Long id, String name, BigDecimal price, String status, String deliveryType) {

    public boolean purchasable() {
        return "ACTIVE".equals(status);
    }
}