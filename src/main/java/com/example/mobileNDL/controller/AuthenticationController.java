package com.example.mobileNDL.controller;

import com.example.mobileNDL.model.request.AuthenRequest;
import com.example.mobileNDL.model.response.AuthenResponse;
import com.example.mobileNDL.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class AuthenticationController {
    UserService userService;
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthenRequest authenRequest) {
        AuthenResponse authenResponse= userService.login(authenRequest.getEmail(), authenRequest.getPassword());
        return ResponseEntity.ok(authenResponse);

    }
}
