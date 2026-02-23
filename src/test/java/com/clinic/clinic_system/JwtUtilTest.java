package com.clinic.clinic_system;

import com.clinic.clinic_system.jwt.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class JwtUtilTest {
    private JwtUtil jwtUtil;

    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil();
    }

    @Test
    void generateAndValidateToken() {
        String username = "testUser";

        // Generate Access Token
        String token = jwtUtil.generateAccessToken(username);

        // Extract username
        String extracted = jwtUtil.extractUsername(token);
        assertThat(extracted).isEqualTo(username);

        // Validate token
        boolean valid = jwtUtil.validateToken(token, username);
        assertThat(valid).isTrue();

        // Token should not be expired immediately
        boolean expired = jwtUtil.isTokenExpired(token);
        assertThat(expired).isFalse();
    }

}
