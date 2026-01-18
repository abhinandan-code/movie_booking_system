package com.booking.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: LockSeatRequest
 */
@Getter
@Setter
@Data
public class LockSeatRequest {
    @NotNull
    private Long showId;

    @NotNull
    private Set<Long> seatIds;
}
