package com.careerlog.auth;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;

@Component
public class JwtProvider {

    private final SecretKey key;
    private final JwtProperties properties;

    public JwtProvider(JwtProperties properties) {
        this.properties = properties;
        // 문자열 secret → HMAC 서명용 키 객체
        this.key = Keys.hmacShaKeyFor(properties.secret().getBytes(StandardCharsets.UTF_8));
    }

    /** userId 를 담은 access token 발급 */
    public String createAccessToken(Long userId) {
        Instant now = Instant.now();
        Instant expiry = now.plus(properties.accessTokenValidity());

        return Jwts.builder()
                .subject(String.valueOf(userId))   // 토큰 주인 = userId
                .issuedAt(Date.from(now))          // 발급 시각
                .expiration(Date.from(expiry))     // 만료 시각
                .signWith(key)                     // 서명 (위조 방지)
                .compact();
    }

    /** 토큰에서 userId 꺼내기. 위조·만료·형식 오류면 JwtException 발생 */
    public Long getUserId(String token) {
        return Long.valueOf(parse(token).getSubject());
    }

    /** 유효한 토큰인지 true / false 로만 확인 */
    public boolean isValid(String token) {
        try {
            parse(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    private Claims parse(String token) {
        return Jwts.parser()
                .verifyWith(key)          // 같은 키로 서명 검증
                .build()
                .parseSignedClaims(token) // 서명 + 만료 시간 자동 검사
                .getPayload();
    }
}