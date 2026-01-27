package com.booking.controller;

import com.booking.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
/**
 * Author: abhinandan
 * Date: 27/01/26
 * <p>
 * Class Name: PaymentController
 *
 * Handles payment-related APIs.
 *
 * This controller simulates payment processing and
 * triggers Kafka events for booking confirmation or cancellation.
 */
@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    /**
     * Processes payment for a booking.
     *
     * Example:
     * POST /payments/process?bookingId=1&success=true
     *
     * @param bookingId booking identifier
     * @param success   payment result (true = success, false = failure)
     */
    @PostMapping("/process")
    public ResponseEntity<String> processPayment(
            @RequestParam Long bookingId,
            @RequestParam boolean success) {

        paymentService.processPayment(bookingId, success);
        return ResponseEntity.ok("Payment processed");
    }
}