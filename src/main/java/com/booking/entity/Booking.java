package com.booking.entity;

import com.booking.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: Booking
 */
@Entity
@Table(name = "bookings") // ✅ MUST match FK target
@Getter
@Setter
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long showId;

    @ElementCollection
    @CollectionTable(
            name = "booking_seats",
            joinColumns = @JoinColumn(name = "booking_id", nullable = false)
    )
    @Column(name = "seat_id", nullable = false)
    private Set<Long> seatIds;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    private Double amount;
}