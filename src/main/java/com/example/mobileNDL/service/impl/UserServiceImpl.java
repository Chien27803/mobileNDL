package com.example.mobileNDL.service.impl;

import com.example.mobileNDL.model.request.client.RegisterRequest;
import com.example.mobileNDL.model.response.AuthenResponse;
import com.example.mobileNDL.model.response.LoginResponse;
import com.example.mobileNDL.repository.AccessTokenRepository;
import com.example.mobileNDL.repository.RefreshTokenRepository;
import com.example.mobileNDL.repository.RoleRepository;
import com.example.mobileNDL.repository.UserRepository;
import com.example.mobileNDL.repository.entity.AccessToken;
import com.example.mobileNDL.repository.entity.RefreshToken;
import com.example.mobileNDL.repository.entity.RoleEntity;
import com.example.mobileNDL.repository.entity.UserEntity;
import com.example.mobileNDL.security.JwtTokenProvider;
import com.example.mobileNDL.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    UserRepository userRepository;
    RoleRepository roleRepository;
    PasswordEncoder passwordEncoder;


    @Override
    public List<UserEntity> getAllUsers() {
        List<UserEntity> list = userRepository.findAll();
        return list;

    }

    @Override
    public void registerUser(RegisterRequest registerRequest)  {
        if( userRepository.existsByUsername(registerRequest.getUsername()))
        {
            throw new RuntimeException("đã tồn tại user");
        }
        else
        {
            RoleEntity role = roleRepository.findByCode("USER").orElseThrow(()-> new RuntimeException("ko thấy role USER"));
            if(registerRequest.getPassword().equals(registerRequest.getConfirmPassword())){
                UserEntity newUser = UserEntity.builder()
                        .username(registerRequest.getUsername())
                        .password(passwordEncoder.encode(registerRequest.getPassword()))
                        .roles(List.of(role))
                        .build();
                userRepository.save(newUser);
            }else {
                log.info("xác nhận mk ko đúng");
            }



        }
    }





}
