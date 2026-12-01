package com.example.vnkapp.dto.coupon;

public record CouponValidationDto(
        String status,
        String error,
        boolean valid
) {}
