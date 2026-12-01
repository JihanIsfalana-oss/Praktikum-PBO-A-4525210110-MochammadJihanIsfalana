package shop.inahuy.customer.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "membership_discount_percent", nullable = false)
    private int membershipDiscountPercent;

    @Column(name = "membership_valid_until")
    private Instant membershipValidUntil;

    protected Customer() {
    }

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void updateProfile(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void activateMembership(int discountPercent, Instant validUntil) {
        this.membershipDiscountPercent = discountPercent;
        this.membershipValidUntil = validUntil;
    }

    public int membershipDiscountPercentAt(Instant now) {
        if (membershipValidUntil == null || now.isAfter(membershipValidUntil)) {
            return 0;
        }
        return membershipDiscountPercent;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Instant getMembershipValidUntil() {
        return membershipValidUntil;
    }
}