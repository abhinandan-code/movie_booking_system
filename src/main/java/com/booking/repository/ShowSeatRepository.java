package com.booking.repository;

import com.booking.entity.ShowSeats;
import com.booking.enums.SeatStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: ShowSeatRepository
 */
@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeats, Long> {

    /**
     * 🔒 Row-level DB lock (important for concurrency)
     *
     * Fetch seats with DB-level lock (FOR UPDATE)
     * Used during booking confirmation or release
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM ShowSeats s WHERE s.id IN :seatIds")
    List<ShowSeats> findAllByIdForUpdate(Collection<Long> seatIds);

    /**
     * Fetch available seats for a show (used for seat listing)
     */
    List<ShowSeats> findByShowIdAndStatus(Long showId, SeatStatus status);
}
