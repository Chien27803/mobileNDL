package com.example.mobileNDL.controller;

import com.example.mobileNDL.model.request.AuthenRequest;
import com.example.mobileNDL.model.request.LogoutRequest;
import com.example.mobileNDL.model.response.ApiResponseDTO;
import com.example.mobileNDL.model.response.AuthenResponse;
import com.example.mobileNDL.model.response.LoginResponse;
import com.example.mobileNDL.model.response.admin.CategoryAdminResponse;
import com.example.mobileNDL.service.AuthenService;
import com.example.mobileNDL.service.UserService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class AuthenticationController {

    AuthenService authenService;
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthenRequest authenRequest, HttpServletResponse response) {
        LoginResponse authenResponse= authenService.login(authenRequest.getUsername(), authenRequest.getPassword());
        ResponseCookie refreshCookie = ResponseCookie.from("refreshToken", authenResponse.getRefreshToken())
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(Duration.ofDays(1))
                .sameSite("Lax")
                .build();

        response.setHeader(HttpHeaders.SET_COOKIE, refreshCookie.toString());
        return ResponseEntity.ok(authenResponse.getAuthenResponse());

    }
    @PostMapping("/logout")
    public ResponseEntity<?> logout(
            @RequestHeader("Authorization") String authHeader,
            @CookieValue(value = "refreshToken", required = false) String refreshToken,HttpServletResponse response
    ) {
        String accessToken = authHeader.replace("Bearer ", "");

        authenService.logout(accessToken, refreshToken);
        ResponseCookie deleteCookie = ResponseCookie.from("refreshToken", "")
                .httpOnly(true)
                .secure(false)   // nếu localhost http
                .path("/")
                .maxAge(0)
                .sameSite("Lax")
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());

        return ResponseEntity.ok("logout successfully");
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(
            @CookieValue(value = "refreshToken", required = false) String refreshToken
    ) {
        if (refreshToken == null || refreshToken.isEmpty()) {
            return ResponseEntity.status(401).body("Refresh token is missing");
        }

        // Gọi service để lấy access token mới
        AuthenResponse response = authenService.refreshToken(refreshToken);

        return ResponseEntity.ok(ApiResponseDTO.builder()
                .result(response)
                .message("Token refreshed successfully")
                .build());
    }
}
