package com.example.mobileNDL.model.request.client;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@NoArgsConstructor // Quan trọng: Để Jackson có thể khởi tạo Object
@AllArgsConstructor // Cần thiết khi đi kèm với @Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RegisterRequest {
    String username;
    String password;
    String confirmPassword;

}
