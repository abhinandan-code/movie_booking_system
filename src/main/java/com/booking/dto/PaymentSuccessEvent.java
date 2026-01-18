package com.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: PaymentSuccessEvent
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentSuccessEvent {
    private String paymentId;
    private Long bookingId;
}
