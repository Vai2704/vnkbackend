package com.example.vnkapp.dto.coupon;

/**
 * Send either the coupon code ({@code REF-WEL-...}) or the coupon UUID.
 */
public record ValidateCouponRequestDto(
        String code,
        String couponId
) {
    public String reference() {
        if (code != null && !code.isBlank()) {
            return code.trim();
        }
        if (couponId != null && !couponId.isBlank()) {
            return couponId.trim();
        }
        throw new IllegalArgumentException("Coupon code is required");
    }
}
