package com.booking.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: LoginRequest
 */
@Getter
@Setter
@Data
public class LoginRequest {

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Password is required")
    private String password;
}
