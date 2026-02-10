package com.example.mobileNDL.service.impl;

import com.example.mobileNDL.model.response.AuthenResponse;
import com.example.mobileNDL.repository.RefreshTokenRepository;
import com.example.mobileNDL.repository.RoleRepository;
import com.example.mobileNDL.repository.UserRepository;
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


@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    UserRepository userRepository;
    RoleRepository roleRepository;
    PasswordEncoder passwordEncoder;
    JwtTokenProvider jwtTokenProvider;
    RefreshTokenRepository refreshTokenRepository;

    @Override
    public List<UserEntity> getAllUsers() {
        List<UserEntity> list = userRepository.findAll();
        return list;

    }

    @Override
    public void registerUser(UserEntity userEntity)  {
        if( userRepository.existsByEmail((userEntity.getEmail())))
        {
            throw new RuntimeException("đã tồn tại user");
        }
        else
        {
            RoleEntity role = roleRepository.findByCode("USER").orElseThrow(()-> new RuntimeException("ko thấy role USER"));


            UserEntity newUser = UserEntity.builder()
                    .email(userEntity.getEmail())
                    .password(passwordEncoder.encode(userEntity.getPassword()))
                    .name(userEntity.getName())
                    .avatar(userEntity.getAvatar())
                    .phone(userEntity.getPhone())
                    .roles(List.of(role))
                    .build();
            userRepository.save(newUser);
        }
    }

    @Override
    public AuthenResponse login(String email, String password) {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Sai mật khẩu");
        }
        List<String> roles = user.getRoles()
                .stream()
                .map(RoleEntity::getCode)
                .toList();

        String accessToken = jwtTokenProvider.generateAccessToken(user.getEmail(),roles);
        String refreshToken = jwtTokenProvider.generateRefreshToken(user.getEmail(),roles);
        RefreshToken redisToken = RefreshToken.builder()
                .id(refreshToken) // Key chính là chuỗi token
                .email(user.getEmail())  // Lưu thêm email để sau này dễ tìm kiếm
                .build();
        refreshTokenRepository.save(redisToken);

        return AuthenResponse.builder()
                .access_token(accessToken)
                .refreshToken(refreshToken)
                .email(user.getEmail())
                .avatar(user.getAvatar())
                .valid(true)
                .build();
    }

}
