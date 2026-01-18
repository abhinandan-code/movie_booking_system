package com.booking.exception;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: SeatAlreadyLockedException
 * Thrown when seat locking fails due to concurrency.
 */
public class SeatAlreadyLockedException extends RuntimeException {
    public SeatAlreadyLockedException(String message) {
        super(message);
    }
}
