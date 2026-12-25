package com.workintech.twitter_clone_api.service;

import io.jsonwebtoken.JwtException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JwtServiceTest {

    private static final String SECRET = "test-secret-key-that-is-long-enough-123456";

    private final JwtService jwtService = new JwtService(SECRET, 60_000);

    @Test
    void returnsEmailFromGeneratedToken() {
        String token = jwtService.generateToken("ada@example.com");

        assertEquals("ada@example.com", jwtService.extractEmail(token));
    }

    @Test
    void rejectsExpiredToken() {
        String token = new JwtService(SECRET, -1_000).generateToken("ada@example.com");

        assertThrows(JwtException.class, () -> jwtService.extractEmail(token));
    }

    @Test
    void rejectsTokenSignedWithAnotherKey() {
        String token = new JwtService("another-secret-key-that-is-long-enough-99", 60_000)
                .generateToken("ada@example.com");

        assertThrows(JwtException.class, () -> jwtService.extractEmail(token));
    }
}
