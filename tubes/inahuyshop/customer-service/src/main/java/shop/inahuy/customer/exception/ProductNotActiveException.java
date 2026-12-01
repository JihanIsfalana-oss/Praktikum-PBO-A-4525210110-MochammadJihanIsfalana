package shop.inahuy.customer.exception;

public class ProductNotActiveException extends RuntimeException {

    private final Long productId;

    public ProductNotActiveException(Long productId) {
        super("Produk tidak aktif dan tidak dapat dibeli: " + productId);
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }
}