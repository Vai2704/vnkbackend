package com.example.vnkapp.controller;

import com.example.vnkapp.dto.coupon.CouponValidationDto;
import com.example.vnkapp.dto.coupon.ValidateCouponRequestDto;
import com.example.vnkapp.security.AuthenticatedUser;
import com.example.vnkapp.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/coupons")
public class CouponController {

    private static final Logger log = LoggerFactory.getLogger(CouponController.class);

    private final OrderService orderService;

    public CouponController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/validate")
    public ResponseEntity<?> validateCoupon(
            @AuthenticationPrincipal AuthenticatedUser currentUser,
            @RequestBody ValidateCouponRequestDto request) {
        log.info("Validate coupon for user: {}", currentUser.getId());
        try {
            if (request == null) {
                throw new IllegalArgumentException("Coupon code is required");
            }
            orderService.validateCoupon(currentUser.getId(), request.reference());
            return ResponseEntity.ok(new CouponValidationDto("Ok", null, true));
        } catch (IllegalArgumentException ex) {
            log.warn("Coupon validation failed for user: {} - {}", currentUser.getId(), ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new CouponValidationDto(null, ex.getMessage(), false));
        } catch (Exception ex) {
            log.error("Coupon validation error for user: {}", currentUser.getId(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new CouponValidationDto(null, "Can't validate coupon due to some issue.", false));
        }
    }
}
