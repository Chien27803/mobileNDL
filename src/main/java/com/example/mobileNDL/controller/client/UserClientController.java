package com.example.mobileNDL.controller.client;

import com.example.mobileNDL.model.request.client.RegisterRequest;
import com.example.mobileNDL.model.response.ApiResponseDTO;
import com.example.mobileNDL.repository.entity.UserEntity;
import com.example.mobileNDL.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class UserClientController {
    UserService userService;
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest) {
        userService.registerUser(registerRequest);
        return ResponseEntity.ok()
                .body(ApiResponseDTO.<Void>builder()
                        .message("Register successfully!")
                        .build())
                ;
    }
    @GetMapping("/hello")
    @PreAuthorize("hasRole('ADMIN')")
    public  ResponseEntity<?> getHello()
    {
        return ResponseEntity.ok("Hello World");
    }

}
