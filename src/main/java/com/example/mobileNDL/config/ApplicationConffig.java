package com.example.mobileNDL.config;

import com.example.mobileNDL.repository.RoleRepository;
import com.example.mobileNDL.repository.UserRepository;
import com.example.mobileNDL.repository.entity.RoleEntity;
import com.example.mobileNDL.repository.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
@Configuration
@Slf4j
@RequiredArgsConstructor
public class ApplicationConffig {
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Bean
    ApplicationRunner init(UserRepository userRepository, RoleRepository roleRepository) {
        return args -> {

            if (userRepository.findByEmail("ndl@admin.com").isEmpty()) {

                    RoleEntity roleEntity = roleRepository.findByCode("ADMIN").orElseThrow(()-> new RuntimeException("ko tìm thấy role admin"));
                    UserEntity userEntity = UserEntity.builder()
                            .email("ndl@admin.com")
                            .password(passwordEncoder.encode("12345"))
                            .roles(List.of(roleEntity))
                            .build();
                    userRepository.save(userEntity);
                    log.info("admin user created with by default password 12345");



            }
        };
    }
}
