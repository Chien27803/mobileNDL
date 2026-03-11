package com.example.mobileNDL.repository.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@RedisHash(value = "access_token", timeToLive = 3600)
public class AccessToken {
    @Id
    private String id; // Đây chính là chuỗi access Token

    @Indexed
    private String username;
}
