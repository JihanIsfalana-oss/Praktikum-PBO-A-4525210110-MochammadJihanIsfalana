package shop.inahuy.customer.adapter.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import shop.inahuy.customer.adapter.web.ApiRequests.RegisterRequest;
import shop.inahuy.customer.adapter.web.ViewModels.CustomerView;
import shop.inahuy.customer.application.CustomerProfileService;

@RestController
@RequestMapping("/api/customers")
public class CustomerRegistrationController {

    private final CustomerProfileService customers;

    public CustomerRegistrationController(CustomerProfileService customers) {
        this.customers = customers;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerView register(@Valid @RequestBody RegisterRequest request) {
        return CustomerView.from(customers.register(request.name(), request.email()));
    }
}