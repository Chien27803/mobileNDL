package com.example.mobileNDL.controller.admin;

import com.example.mobileNDL.model.response.ApiResponseDTO;
import com.example.mobileNDL.repository.entity.UserEntity;
import com.example.mobileNDL.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class UserAdminController {
    UserService userService;
    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getUsers() {

        return ResponseEntity.ok()
                .body(ApiResponseDTO.<List<UserEntity>>builder()
                        .result(userService.getAllUsers())
                .build())
                ;

    }

}
