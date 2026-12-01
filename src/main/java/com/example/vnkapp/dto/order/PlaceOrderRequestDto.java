package com.example.vnkapp.dto.order;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record PlaceOrderRequestDto(
        @NotNull(message = "Address ID is required")
        UUID addressId,

        /** Coupon code such as {@code REF-WEL-XXXX}. Omit it to place the order with no discount. */
        String couponCode,

        /** Optional coupon UUID. Used only when {@code couponCode} is not sent. */
        String couponId,

        String notes
) {
    public String couponReference() {
        if (couponCode != null && !couponCode.isBlank()) {
            return couponCode.trim();
        }
        if (couponId != null && !couponId.isBlank()) {
            return couponId.trim();
        }
        return null;
    }
}
