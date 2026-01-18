package com.booking.consumer;

import com.booking.dto.PaymentSuccessEvent;
import com.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: PaymentSuccessConsumer
 */
@Component
@RequiredArgsConstructor
public class PaymentSuccessConsumer {

    private final BookingService bookingService;

    @KafkaListener(
            topics = "payment-success-topic",
            groupId = "booking-service-group"
    )
    public void consume(PaymentSuccessEvent event) {

        bookingService.confirmBooking(event.getBookingId());
    }
}
