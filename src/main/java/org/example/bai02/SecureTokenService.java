package org.example.bai02;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class SecureTokenService {

    private static final String SECRET_KEY =
            System.getenv("JWT_SECRET_KEY");

    private static final long ACCESS_TOKEN_EXPIRATION_MINUTES = 15;

    private SecretKey getSigningKey() {

        if (SECRET_KEY == null || SECRET_KEY.length() < 32) {
            throw new RuntimeException(
                    "JWT_SECRET_KEY không tồn tại hoặc quá yếu"
            );
        }

        return Keys.hmacShaKeyFor(
                SECRET_KEY.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String generateAccessToken(String username) {

        Instant now = Instant.now();

        Instant expiry =
                now.plus(
                        ACCESS_TOKEN_EXPIRATION_MINUTES,
                        ChronoUnit.MINUTES
                );

        return Jwts.builder()
                .subject(username)
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiry))
                .signWith(getSigningKey())
                .compact();
    }

    public boolean validateToken(String token) {

        try {

            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);

            System.out.println("Token hợp lệ");

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Token validation failed: "
                            + e.getMessage()
            );

            return false;
        }
    }
}