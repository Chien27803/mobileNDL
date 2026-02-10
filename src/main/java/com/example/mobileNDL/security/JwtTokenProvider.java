package com.example.mobileNDL.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
@PropertySource("classpath:application.yml")
public class JwtTokenProvider {

    @Value("${jwt_secret}")
    private String JWT_SECRET ;
    private final long ACCESS_TOKEN_EXPIRATION = 3600000L; // 1 giờ
    private final long REFRESH_TOKEN_EXPIRATION = 86400000L; // 7 ngày

    public String generateAccessToken(String email, List<String> roles) {
        return generateToken(email, ACCESS_TOKEN_EXPIRATION,roles);
    }
    public String generateRefreshToken(String email,List<String> roles) {
        return generateToken(email, REFRESH_TOKEN_EXPIRATION,roles);
    }

    private String generateToken(String email, long expiration,List<String> roles) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);
        return Jwts.builder()
                .setSubject(email)
                .claim("scope", roles)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(Keys.hmacShaKeyFor(JWT_SECRET.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }
}
