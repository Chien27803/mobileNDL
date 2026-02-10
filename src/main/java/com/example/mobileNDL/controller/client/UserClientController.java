package com.example.mobileNDL.controller.client;

import com.example.mobileNDL.model.response.ApiResponseDTO;
import com.example.mobileNDL.repository.entity.UserEntity;
import com.example.mobileNDL.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class UserClientController {
    UserService userService;
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserEntity userEntity) {
        userService.registerUser(userEntity);
        return ResponseEntity.ok()
                .body(ApiResponseDTO.<Void>builder()
                        .message("Register successfully!")
                        .build())
                ;
    }

}
