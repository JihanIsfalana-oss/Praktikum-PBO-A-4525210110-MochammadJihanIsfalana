package shop.inahuy.customer.application;

import java.time.Clock;
import java.time.temporal.ChronoUnit;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shop.inahuy.customer.domain.Customer;
import shop.inahuy.customer.domain.CustomerRepository;
import shop.inahuy.customer.exception.CustomerNotFoundException;

@Service
public class CustomerProfileService {

    private final CustomerRepository customers;
    private final CatalogClient catalog;
    private final Clock clock;

    public CustomerProfileService(CustomerRepository customers, CatalogClient catalog, Clock clock) {
        this.customers = customers;
        this.catalog = catalog;
        this.clock = clock;
    }

    public Customer get(Long id) {
        return customers.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
    }

    @Transactional
    public Customer register(String name, String email) {
        return customers.save(new Customer(name, email));
    }

    @Transactional
    public Customer updateProfile(Long id, String name, String email) {
        Customer customer = get(id);
        customer.updateProfile(name, email);
        return customers.save(customer);
    }

    @Transactional
    public Customer activateMembership(Long id, Long planId) {
        Customer customer = get(id);
        PlanSnapshot plan = catalog.fetchPlan(planId);
        customer.activateMembership(plan.discountPercent(),
                clock.instant().plus(plan.durationDays(), ChronoUnit.DAYS));
        return customers.save(customer);
    }
}