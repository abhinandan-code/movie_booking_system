package com.booking.controller;

import com.booking.dto.BookingResponse;
import com.booking.dto.LockSeatRequest;
import com.booking.entity.Booking;
import com.booking.security.AuthUser;
import com.booking.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: BookingController
 * Handles seat booking related APIs.
 */
@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
@Validated
public class BookingController {

    private final BookingService bookingService;

    /**
     * Locks selected seats for a user.
     */
    @PostMapping("/lock")
    public ResponseEntity<BookingResponse> lockSeats(
            @Valid @RequestBody LockSeatRequest request,
            Authentication authentication) {

        System.out.println(authentication.getPrincipal().getClass());

        AuthUser authUser = (AuthUser) authentication.getPrincipal();
        Long userId = authUser.userId();

        Booking booking = bookingService.lockSeats(
                userId,
                request.getShowId(),
                request.getSeatIds()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new BookingResponse(
                        booking.getId(),
                        booking.getStatus(),
                        booking.getAmount()));
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingResponse> getBooking(
            @PathVariable Long bookingId,
            Authentication authentication) {

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("Unauthorized");
        }

        Object principal = authentication.getPrincipal();
        if (!(principal instanceof AuthUser authUser)) {
            throw new RuntimeException("Invalid principal");
        }

        Booking booking = bookingService.getBookingByIdAndUser(
                bookingId,
                authUser.userId()
        );

        return ResponseEntity.ok(
                new BookingResponse(
                        booking.getId(),
                        booking.getStatus(),
                        booking.getAmount()
                )
        );
    }
}
