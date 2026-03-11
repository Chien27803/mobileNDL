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
    private final long REFRESH_TOKEN_EXPIRATION = 86400000L; // 1 ngày

    public String generateAccessToken(String username, List<String> roles,String jti) {
        return generateAToken(username, ACCESS_TOKEN_EXPIRATION,roles,jti);
    }
    public String generateRefreshToken(String username,List<String> roles) {
        return generateRToken(username, REFRESH_TOKEN_EXPIRATION,roles);
    }
    private String generateAToken(String username, long expiration,List<String> roles,String jti) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);
        return Jwts.builder()
                .setSubject(username)
                .claim("scope", roles)
                .setId(jti)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(Keys.hmacShaKeyFor(JWT_SECRET.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

    private String generateRToken(String username, long expiration,List<String> roles) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);
        return Jwts.builder()
                .setSubject(username)
                .claim("scope", roles)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(Keys.hmacShaKeyFor(JWT_SECRET.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }
}
