package shop.inahuy.customer.adapter.web;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import shop.inahuy.customer.adapter.web.ApiRequests.MembershipRequest;
import shop.inahuy.customer.adapter.web.ApiRequests.ProfileRequest;
import shop.inahuy.customer.adapter.web.ViewModels.CustomerView;
import shop.inahuy.customer.application.CustomerProfileService;

@RestController
@RequestMapping("/api/customers/{customerId}")
public class CustomerController {

    private final CustomerProfileService customers;

    public CustomerController(CustomerProfileService customers) {
        this.customers = customers;
    }

    @GetMapping
    public CustomerView get(@PathVariable Long customerId) {
        return CustomerView.from(customers.get(customerId));
    }

    @PutMapping
    public CustomerView update(@PathVariable Long customerId, @Valid @RequestBody ProfileRequest request) {
        return CustomerView.from(customers.updateProfile(customerId, request.name(), request.email()));
    }

    @PostMapping("/membership")
    public CustomerView membership(@PathVariable Long customerId, @Valid @RequestBody MembershipRequest request) {
        return CustomerView.from(customers.activateMembership(customerId, request.planId()));
    }
}