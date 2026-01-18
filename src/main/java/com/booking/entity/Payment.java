package com.booking.entity;

import com.booking.enums.PaymentStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: Payment
 */
@Entity
@Getter
@Setter
public class Payment {

    @Id
    private String paymentId;

    private Long bookingId;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;
}
