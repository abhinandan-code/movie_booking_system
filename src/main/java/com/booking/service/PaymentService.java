package com.booking.service;

import com.booking.dto.PaymentFailureEvent;
import com.booking.dto.PaymentSuccessEvent;
import com.booking.entity.Payment;
import com.booking.enums.PaymentStatus;
import com.booking.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: PaymentService
 */
@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepo;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void processPayment(Long bookingId, boolean success) {

        String paymentId = UUID.randomUUID().toString();

        Payment payment = new Payment();
        payment.setPaymentId(paymentId);
        payment.setBookingId(bookingId);

        if (success) {
            payment.setStatus(PaymentStatus.SUCCESS);
            paymentRepo.save(payment);

            kafkaTemplate.send(
                    "payment-success-topic",
                    new PaymentSuccessEvent(paymentId, bookingId)
            );

        } else {
            payment.setStatus(PaymentStatus.FAILED);
            paymentRepo.save(payment);

            kafkaTemplate.send(
                    "payment-failure-topic",
                    new PaymentFailureEvent(paymentId, bookingId, "PAYMENT_FAILED")
            );
        }
    }
}
