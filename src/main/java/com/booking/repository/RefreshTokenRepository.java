package com.booking.repository;

import com.booking.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: RefreshTokenRepository
 */
public interface RefreshTokenRepository
        extends JpaRepository<RefreshToken, String> {

    void deleteByUserId(Long userId);
}
