package com.example.mobileNDL.model.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class LoginResponse {
    AuthenResponse authenResponse;
    String refreshToken;
}
