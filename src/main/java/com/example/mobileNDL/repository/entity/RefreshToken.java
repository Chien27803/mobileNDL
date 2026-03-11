package com.example.mobileNDL.repository.entity;

import org.springframework.data.annotation.Id;
import lombok.*;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@RedisHash(value = "refresh_token", timeToLive = 86400) // TTL: 1 ngày (tính bằng giây)
public class RefreshToken {
    @Id
    private String id; // Đây chính là chuỗi Refresh Token

    @Indexed
    private String username; // Dùng để tìm kiếm token theo user
}
