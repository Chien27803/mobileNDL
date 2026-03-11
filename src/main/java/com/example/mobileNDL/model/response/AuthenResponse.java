package com.example.mobileNDL.model.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthenResponse {
    String access_token;
    Boolean valid;
    String username;
    String avatar;
    List<String> roles;
}
