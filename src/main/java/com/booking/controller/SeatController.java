package com.booking.controller;

import com.booking.entity.ShowSeats;
import com.booking.enums.SeatStatus;
import com.booking.repository.ShowSeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: SeatController
 */
@RestController
@RequestMapping("/seats")
@RequiredArgsConstructor
public class SeatController {

    private final ShowSeatRepository seatRepo;

    /**
     * Fetch all AVAILABLE seats for a given show.
     *
     * Purpose:
     * - Used by UI to render seat selection
     * - Ensures users can only choose free seats
     *
     * Important:
     * - Reads from DB (source of truth)
     * - Redis locks are handled separately
     *
     * @param showId the show identifier
     * @return list of available seats
     */
    @GetMapping("/available/{showId}")
    public List<ShowSeats> getAvailableSeats(@PathVariable Long showId) {
        return seatRepo.findByShowIdAndStatus(showId, SeatStatus.AVAILABLE);
    }
}