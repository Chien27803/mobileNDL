package com.example.mobileNDL.service;

import com.example.mobileNDL.model.request.client.RegisterRequest;
import com.example.mobileNDL.model.response.AuthenResponse;
import com.example.mobileNDL.model.response.LoginResponse;
import com.example.mobileNDL.repository.entity.UserEntity;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface UserService {
    List<UserEntity> getAllUsers();
    void registerUser(@RequestBody RegisterRequest registerRequest);




}
