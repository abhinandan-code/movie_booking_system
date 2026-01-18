package com.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: TokenResponse
 */
@AllArgsConstructor
@Getter
public class TokenResponse {
    private String accessToken;
    private String refreshToken;
}
