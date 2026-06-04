package org.example.bai02;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        SecureTokenService service =
                new SecureTokenService();

        String username = "testUser";


        System.out.println("=== TOKEN HỢP LỆ ===");

        String validToken =
                service.generateAccessToken(username);

        System.out.println(validToken);

        System.out.println();

        System.out.println(
                "Validate token thật: "
                        + service.validateToken(validToken)
        );


        System.out.println();
        System.out.println("=== TOKEN GIẢ MẠO ===");

        String fakeSecret =
                "fakeSecretKeyfakeSecretKey123456";

        SecretKey attackerKey =
                Keys.hmacShaKeyFor(
                        fakeSecret.getBytes(
                                StandardCharsets.UTF_8
                        )
                );

        String forgedToken = Jwts.builder()
                .subject("admin")
                .issuedAt(new Date())
                .expiration(
                        Date.from(
                                Instant.now()
                                        .plus(
                                                15,
                                                ChronoUnit.MINUTES
                                        )
                        )
                )
                .signWith(attackerKey)
                .compact();

        System.out.println(forgedToken);

        System.out.println();

        System.out.println(
                "Validate forged token: "
                        + service.validateToken(forgedToken)
        );


        System.out.println();
        System.out.println("=== TOKEN HẾT HẠN ===");

        System.out.println(
                "Token sẽ hết hạn sau 15 phút"
        );

        // Demo thực tế:
        // Thread.sleep(15 * 60 * 1000);

        System.out.println(
                "Sau khi hết hạn validate sẽ trả false"
        );
    }
}
