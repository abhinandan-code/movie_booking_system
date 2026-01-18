package com.booking.controller;

import com.booking.dto.LoginRequest;
import com.booking.dto.TokenResponse;
import com.booking.entity.RefreshToken;
import com.booking.entity.User;
import com.booking.enums.Role;
import com.booking.repository.RefreshTokenRepository;
import com.booking.repository.UserRepository;
import com.booking.security.AuthUser;
import com.booking.utility.JwtUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: AuthController
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final RefreshTokenRepository refreshTokenRepository;

    @PostMapping("/register")
    public String register(@RequestBody LoginRequest request) {

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);

        userRepository.save(user);
        return "USER REGISTERED";
    }

    /**
     * Authenticates user using username + password
     */
    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "Invalid username or password"
                        )
                );

        // 🔐 STRICT password validation
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid username or password"
            );
        }

        String accessToken = jwtUtil.generateToken(
                user.getId(),
                List.of(user.getRole().name()),
                10 * 60 * 1000
        );

        String refreshToken = UUID.randomUUID().toString();

        refreshTokenRepository.save(
                new RefreshToken(
                        refreshToken,
                        user.getId(),
                        Instant.now().plus(7, ChronoUnit.DAYS)
                )
        );

        return new TokenResponse(accessToken, refreshToken);
    }


    @PostMapping("/refresh")
    public TokenResponse refresh(@RequestParam String refreshToken) {

        RefreshToken token = refreshTokenRepository.findById(refreshToken)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        if (token.getExpiry().isBefore(Instant.now())) {
            throw new RuntimeException("Refresh token expired");
        }

        String newAccessToken =
                jwtUtil.generateToken(
                        token.getUserId(),
                        List.of("USER"),
                        10 * 60 * 1000
                );

        return new TokenResponse(newAccessToken, refreshToken);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(Authentication authentication) {

        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.ok("LOGOUT SUCCESSFUL");
        }

        Object principal = authentication.getPrincipal();

        if (principal instanceof AuthUser authUser) {
            refreshTokenRepository.deleteByUserId(authUser.userId());
        }

        return ResponseEntity.ok("LOGOUT SUCCESSFUL");
    }
}
