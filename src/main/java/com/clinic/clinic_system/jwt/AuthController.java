package com.clinic.clinic_system.jwt;



import com.clinic.clinic_system.AppLogger;
import com.clinic.clinic_system.exceptions.LoginFailedException;
import com.clinic.clinic_system.exceptions.LogoutFailedException;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.*;

import com.clinic.clinic_system.exceptions.LoginFailedException;
import com.clinic.clinic_system.exceptions.LogoutFailedException;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private static final Logger logger = AppLogger.getLogger(AuthController.class);
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final TokenBlacklist tokenBlacklist;

    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository,
                          JwtUtil jwtUtil,
                          TokenBlacklist tokenBlacklist,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.tokenBlacklist = tokenBlacklist;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody User user) {
        User existingUser = userRepository.findByUsername(user.getUsername())
                .orElseThrow(() -> new LoginFailedException("Invalid username or password"));

        logger.info("Login attempt for user: {}", user.getUsername());

        if (!passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            throw new LoginFailedException("Invalid username or password");
        }

        String accessToken = jwtUtil.generateAccessToken(existingUser.getUsername());
        String refreshToken = jwtUtil.generateRefreshToken(existingUser.getUsername());

        Map<String, String> tokens = new HashMap<>();
        tokens.put("accessToken", accessToken);
        tokens.put("refreshToken", refreshToken);

        return ResponseEntity.ok(tokens);
    }

    // -------------------------
    // Refresh endpoint
    // -------------------------
    @PostMapping("/refresh")
    public ResponseEntity<Map<String, String>> refresh(@RequestHeader("Authorization") String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new LoginFailedException("Missing or invalid Authorization header");
        }

        String refreshToken = authHeader.substring(7);

        // Check blacklist
        if (tokenBlacklist.isBlacklisted(refreshToken)) {
            throw new LoginFailedException("Refresh token revoked");
        }

        String username = jwtUtil.extractUsername(refreshToken);

        if (!jwtUtil.validateToken(refreshToken, username)) {
            throw new LoginFailedException("Invalid or expired refresh token");
        }

        String newAccessToken = jwtUtil.generateAccessToken(username);

        Map<String, String> response = new HashMap<>();
        response.put("accessToken", newAccessToken);
        response.put("refreshToken", refreshToken); // refresh token stays the same

        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new LogoutFailedException("Missing or invalid Authorization header");
        }

        String token = authHeader.substring(7);
        tokenBlacklist.addToken(token);

        return ResponseEntity.ok("Logged out successfully");
    }
}