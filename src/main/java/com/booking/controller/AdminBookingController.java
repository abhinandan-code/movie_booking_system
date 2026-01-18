package com.booking.controller;

import com.booking.entity.Booking;
import com.booking.entity.ShowSeats;
import com.booking.enums.SeatStatus;
import com.booking.repository.BookingRepository;
import com.booking.repository.ShowSeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Admin controller responsible for managing bookings and seats.
 *
 * This controller exposes privileged operations that are restricted
 * to ADMIN users only, such as:
 * - Viewing all bookings
 * - Forcing seat bookings (bypassing Redis locks)
 * - Blocking seats for maintenance
 * - Viewing seat status for a show
 *
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: AdminBookingController
 */
@RestController
@RequestMapping("/admin/bookings")
@RequiredArgsConstructor
public class AdminBookingController {

    private final BookingRepository bookingRepo;
    private final ShowSeatRepository seatRepo;

    /**
     * Fetches all bookings in the system.
     *
     * Purpose:
     * - Used by admins to monitor system-wide bookings
     * - Useful for dashboards, audits, and support
     *
     * @return list of all bookings across all users and shows
     */
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    /**
     * Forcefully books seats for a show.
     *
     * Purpose:
     * - Allows admins to bypass Redis seat locks
     * - Used in exceptional scenarios such as:
     *   - Manual booking
     *   - System recovery
     *   - Customer support intervention
     *
     * Behavior:
     * - Applies DB-level row locking
     * - Immediately marks seats as BOOKED
     * - Does not involve payment or Redis locking
     *
     * @param showId  the show for which seats are booked
     * @param seatIds list of seat IDs to be force booked
     * @return confirmation message
     */
    @PostMapping("/force-book")
    public ResponseEntity<String> forceBook(
            @RequestParam Long showId,
            @RequestBody List<Long> seatIds) {

        List<ShowSeats> seats = seatRepo.findAllByIdForUpdate(seatIds);

        seats.forEach(seat -> seat.setStatus(SeatStatus.BOOKED));

        return ResponseEntity.ok("Seats force booked by admin");
    }

    /**
     * Blocks seats so they cannot be booked by users.
     *
     * Purpose:
     * - Used during maintenance, repairs, or operational restrictions
     * - Blocked seats are excluded from availability listings
     *
     * Behavior:
     * - Updates seat status to BLOCKED
     * - Users cannot lock or book these seats
     *
     * @param seatIds list of seat IDs to be blocked
     */
    @PostMapping("/seats/block")
    public void blockSeats(@RequestBody List<Long> seatIds) {
        seatRepo.findAllById(seatIds)
                .forEach(seat -> seat.setStatus(SeatStatus.BLOCKED));
    }

    /**
     * Fetches seats for a given show filtered by seat status.
     *
     * Purpose:
     * - Enables admins to inspect seat distribution per show
     * - Useful for analytics, troubleshooting, and reporting
     *
     * Example usage:
     * - Get all AVAILABLE seats
     * - Get all BOOKED seats
     * - Get all BLOCKED seats
     *
     * @param showId the show identifier
     * @param status seat status to filter by
     * @return list of seats matching the given status
     */
    @GetMapping("/seats/{showId}")
    public List<ShowSeats> getSeatsByStatus(
            @PathVariable Long showId,
            @RequestParam SeatStatus status) {

        return seatRepo.findByShowIdAndStatus(showId, status);
    }

    /**
     * Creates seats for a show.
     *
     * Purpose:
     * - Initializes seat data before booking starts
     * - Used during show or screen setup
     *
     * Behavior:
     * - Creates seats with status AVAILABLE
     * - One record per seat number
     *
     * Example:
     * POST /admin/seats/create?showId=101
     * Body: ["A1", "A2", "B1"]
     *
     * @param showId  show identifier
     * @param seatNos seat numbers to create
     * @return success message
     */
    @PostMapping("/admin/seats/create")
    public ResponseEntity<String> createSeats(
            @RequestParam Long showId,
            @RequestBody List<String> seatNos) {

        List<ShowSeats> seats = seatNos.stream()
                .map(seatNo -> {
                    ShowSeats seat = new ShowSeats();
                    seat.setShowId(showId);
                    seat.setSeatNo(seatNo);
                    seat.setStatus(SeatStatus.AVAILABLE);
                    return seat;
                })
                .toList();

        seatRepo.saveAll(seats);
        return ResponseEntity.ok("Seats created successfully");
    }


}
