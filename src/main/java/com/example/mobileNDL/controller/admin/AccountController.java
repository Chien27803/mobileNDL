package com.example.mobileNDL.controller.admin;

import com.example.mobileNDL.model.response.ApiResponseDTO;
import com.example.mobileNDL.model.response.UserDTO;
import com.example.mobileNDL.repository.entity.UserEntity;
import com.example.mobileNDL.service.AccountAdminService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/account")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class AccountController {
    AccountAdminService accountAdminService;
    @GetMapping("/pagination")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> pagination(@RequestParam(name="page") Long page,@RequestParam(name="size") Long size) {

        return ResponseEntity.ok()
                .body(ApiResponseDTO.<List<UserDTO>>builder()
                        .result(accountAdminService.pagination(page,size))
                .build());

    }

}
