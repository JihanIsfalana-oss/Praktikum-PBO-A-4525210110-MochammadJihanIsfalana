package shop.inahuy.customer.exception;

public class ProductNotFoundException extends RuntimeException {

    private final Long productId;

    public ProductNotFoundException(Long productId) {
        super("Produk tidak ditemukan di katalog: " + productId);
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }
}