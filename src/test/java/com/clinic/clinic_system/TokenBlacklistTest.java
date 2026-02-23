package com.clinic.clinic_system;

import com.clinic.clinic_system.jwt.TokenBlacklist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class TokenBlacklistTest {

        private TokenBlacklist tokenBlacklist;

        @BeforeEach
        void setUp() {
            tokenBlacklist = new TokenBlacklist();
        }

        @Test
        void addAndCheckToken() {
            String token = "abc123";
            assertThat(tokenBlacklist.isBlacklisted(token)).isFalse();

            tokenBlacklist.addToken(token);
            assertThat(tokenBlacklist.isBlacklisted(token)).isTrue();
        }
}
