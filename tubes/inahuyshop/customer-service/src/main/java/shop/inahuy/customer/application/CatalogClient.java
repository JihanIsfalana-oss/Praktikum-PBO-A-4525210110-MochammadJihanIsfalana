package shop.inahuy.customer.application;

import java.time.Duration;
import java.util.List;
import java.util.function.Supplier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import shop.inahuy.customer.exception.CatalogUnavailableException;
import shop.inahuy.customer.exception.ProductNotFoundException;
import shop.inahuy.customer.exception.VoucherRejectedException;

@Component
public class CatalogClient {

    private final RestClient restClient;

    public CatalogClient(RestClient.Builder builder, @Value("${admin.base-url}") String baseUrl) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(2));
        factory.setReadTimeout(Duration.ofSeconds(3));
        this.restClient = builder.baseUrl(baseUrl).requestFactory(factory).build();
    }

    public ProductSnapshot fetchProduct(Long productId) {
        return call(() -> restClient.get()
                .uri("/api/internal/products/{id}", productId)
                .retrieve()
                .onStatus(s -> s.value() == 404, (req, res) -> {
                    throw new ProductNotFoundException(productId);
                })
                .body(ProductSnapshot.class));
    }

    public List<ProductSnapshot> fetchCatalog() {
        return call(() -> restClient.get()
                .uri("/api/internal/products")
                .retrieve()
                .body(new ParameterizedTypeReference<List<ProductSnapshot>>() {}));
    }

    public VoucherSnapshot fetchVoucher(String code) {
        return call(() -> restClient.get()
                .uri("/api/internal/vouchers/{code}", code)
                .retrieve()
                .onStatus(s -> s.value() == 404 || s.value() == 422, (req, res) -> {
                    throw new VoucherRejectedException(code, "tidak valid atau sudah tidak berlaku");
                })
                .body(VoucherSnapshot.class));
    }

    public VoucherSnapshot redeemVoucher(String code) {
        return call(() -> restClient.post()
                .uri("/api/internal/vouchers/{code}/redeem", code)
                .retrieve()
                .onStatus(s -> s.value() == 404 || s.value() == 422, (req, res) -> {
                    throw new VoucherRejectedException(code, "tidak dapat ditebus");
                })
                .body(VoucherSnapshot.class));
    }

    public PlanSnapshot fetchPlan(Long planId) {
        return call(() -> restClient.get()
                .uri("/api/internal/membership-plans/{id}", planId)
                .retrieve()
                .onStatus(s -> s.value() == 404, (req, res) -> {
                    throw new IllegalArgumentException("Paket membership tidak ditemukan: " + planId);
                })
                .body(PlanSnapshot.class));
    }

    private <T> T call(Supplier<T> action) {
        try {
            return action.get();
        } catch (ResourceAccessException ex) {
            throw new CatalogUnavailableException("admin-service tidak dapat dihubungi: " + ex.getMessage());
        } catch (RestClientResponseException ex) {
            if (ex.getStatusCode().is5xxServerError()) {
                throw new CatalogUnavailableException("admin-service mengembalikan " + ex.getStatusCode());
            }
            throw ex;
        }
    }
}