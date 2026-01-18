package com.booking.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: LuaSeatLockService
 */
@Service
@RequiredArgsConstructor
public class LuaSeatLockService {

    private final RedisTemplate<String, String> redisTemplate;
    private final DefaultRedisScript<Long> lockSeatsScript;

    public boolean lockSeats(Long showId, Set<Long> seatIds, Long userId) {

        List<String> keys = seatIds.stream()
                .map(id -> "seat:" + showId + ":" + id)
                .toList();

        Long result = redisTemplate.execute(
                lockSeatsScript,
                keys,
                userId.toString(),
                "300"
        );

        return result != null && result == 1;
    }
}
