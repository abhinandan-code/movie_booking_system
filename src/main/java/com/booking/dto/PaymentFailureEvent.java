package com.booking.dto;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: PaymentFailureEvent
 */

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Fired when payment fails
 */
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentFailureEvent {

    private String paymentId;
    private Long bookingId;
    private String reason; // optional but useful
}