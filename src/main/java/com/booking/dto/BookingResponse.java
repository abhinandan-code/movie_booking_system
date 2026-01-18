package com.booking.dto;

import com.booking.enums.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: BookingResponse
 */
@Getter
@Setter
@AllArgsConstructor
public class BookingResponse {

    private Long bookingId;
    private BookingStatus status;
    private Double amount;
}
