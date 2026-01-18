package com.booking.entity;

import com.booking.enums.SeatStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: ShowSeat
 */
@Entity
@Getter
@Setter
public class ShowSeats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long showId;
    private String seatNo;

    @Enumerated(EnumType.STRING)
    private SeatStatus status;
}
