package com.example.mobileNDL.repository.entity;

import jakarta.persistence.Id;
import lombok.*;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@RedisHash(value = "refresh_token", timeToLive = 604800) // TTL: 7 ngày (tính bằng giây)
public class RefreshToken {
    @Id
    private String id; // Đây chính là chuỗi Refresh Token

    @Indexed
    private String email; // Dùng để tìm kiếm token theo user
}
