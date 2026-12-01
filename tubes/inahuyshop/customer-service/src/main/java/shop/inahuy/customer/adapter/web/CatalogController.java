package shop.inahuy.customer.adapter.web;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import shop.inahuy.customer.application.CatalogClient;
import shop.inahuy.customer.application.ProductSnapshot;

@RestController
public class CatalogController {

    private final CatalogClient catalog;

    public CatalogController(CatalogClient catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/api/catalog/products")
    public List<ProductSnapshot> products() {
        return catalog.fetchCatalog().stream()
                .filter(ProductSnapshot::purchasable)
                .toList();
    }
}