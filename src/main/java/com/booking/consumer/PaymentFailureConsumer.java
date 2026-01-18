package com.booking.consumer;

import com.booking.dto.PaymentFailureEvent;
import com.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: PaymentFailureConsumer
 */
@Component
@RequiredArgsConstructor
public class PaymentFailureConsumer {

    private final BookingService bookingService;

    @KafkaListener(
            topics = "payment-failure-topic",
            groupId = "booking-service-group"
    )
    public void consume(PaymentFailureEvent event) {
        bookingService.handlePaymentFailure(event.getBookingId());
    }
}
