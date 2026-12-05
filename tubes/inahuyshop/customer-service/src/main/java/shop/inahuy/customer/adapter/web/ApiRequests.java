package shop.inahuy.customer.adapter.web;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public final class ApiRequests {

    private ApiRequests() {
    }

    public record RegisterRequest(@NotBlank String name, @NotBlank @Email String email) {
    }

    public record AddToCartRequest(@NotNull Long productId) {
    }

    public record CheckoutRequest(String voucherCode) {
    }

    public record PayRequest(@NotBlank String method) {
    }

    public record ProfileRequest(@NotBlank String name, @NotBlank @Email String email) {
    }

    public record MembershipRequest(@NotNull Long planId) {
    }

    public record StatusRequest(@NotBlank String status) {
    }
}