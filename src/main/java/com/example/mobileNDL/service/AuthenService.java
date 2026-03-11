package com.example.mobileNDL.service;

import com.example.mobileNDL.model.response.AuthenResponse;
import com.example.mobileNDL.model.response.LoginResponse;
import org.springframework.web.bind.annotation.RequestBody;

public interface AuthenService {
    LoginResponse login(@RequestBody String username, String password);
    void logout(String accessToken, String refreshToken);
    AuthenResponse refreshToken(String refreshToken);
}
