package com.booking.service;

import com.booking.entity.Booking;
import com.booking.entity.ShowSeats;
import com.booking.enums.BookingStatus;
import com.booking.enums.SeatStatus;
import com.booking.exception.SeatAlreadyLockedException;
import com.booking.repository.BookingRepository;
import com.booking.repository.ShowSeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: BookingService
 * Core booking business logic.
 */
@Service
@RequiredArgsConstructor
public class BookingService {

    private final LuaSeatLockService seatLockService;
    private final BookingRepository bookingRepo;
    private final ShowSeatRepository seatRepo;

    /**
     * Locks seats using Redis Lua script.
     */
    public Booking lockSeats(Long userId, Long showId, Set<Long> seatIds) {

        boolean locked = seatLockService.lockSeats(showId, seatIds, userId);
        if (!locked) {
            throw new SeatAlreadyLockedException("One or more seats already locked");
        }

        Booking booking = new Booking();
        booking.setUserId(userId);
        booking.setShowId(showId);
        booking.setSeatIds(seatIds);
        booking.setStatus(BookingStatus.INITIATED);
        booking.setAmount(seatIds.size() * 250.0);

        return bookingRepo.save(booking);
    }


    /**
     * Confirms booking after payment success.
     */
    @Transactional
    public void confirmBooking(Long bookingId) {

        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Set<Long> seatIds = booking.getSeatIds(); // ✅ correct source

        List<ShowSeats> seats = seatRepo.findAllByIdForUpdate(seatIds);
        seats.forEach(seat -> seat.setStatus(SeatStatus.BOOKED));

        booking.setStatus(BookingStatus.CONFIRMED);
    }


    public Booking getBookingByIdAndUser(Long bookingId, Long userId) {
        return bookingRepo
                .findByIdAndUserId(bookingId, userId)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found or access denied")
                );
    }

    @Transactional
    public void handlePaymentFailure(Long bookingId) {

        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Set<Long> seatIds = booking.getSeatIds();

        List<ShowSeats> seats = seatRepo.findAllByIdForUpdate(seatIds);

        // 🔄 Release seats
        seats.forEach(seat -> seat.setStatus(SeatStatus.AVAILABLE));

        booking.setStatus(BookingStatus.FAILED);
    }


}
