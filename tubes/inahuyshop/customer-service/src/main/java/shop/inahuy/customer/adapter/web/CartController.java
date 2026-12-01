package shop.inahuy.customer.adapter.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import shop.inahuy.customer.adapter.web.ApiRequests.AddToCartRequest;
import shop.inahuy.customer.adapter.web.ViewModels.CartView;
import shop.inahuy.customer.application.CartService;

@RestController
@RequestMapping("/api/customers/{customerId}/cart")
public class CartController {

    private final CartService carts;

    public CartController(CartService carts) {
        this.carts = carts;
    }

    @GetMapping
    public CartView get(@PathVariable Long customerId) {
        return CartView.from(carts.get(customerId));
    }

    @PostMapping("/items")
    @ResponseStatus(HttpStatus.CREATED)
    public CartView add(@PathVariable Long customerId, @Valid @RequestBody AddToCartRequest request) {
        return CartView.from(carts.addItem(customerId, request.productId()));
    }
}