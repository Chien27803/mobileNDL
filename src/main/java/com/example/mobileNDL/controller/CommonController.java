package com.example.mobileNDL.controller;

import com.example.mobileNDL.model.response.ApiResponseDTO;
import com.example.mobileNDL.model.response.admin.CategoryAdminResponse;
import com.example.mobileNDL.service.CategoryService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/common")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class CommonController {
    CategoryService categoryService;
    @GetMapping("/categories")
    public ResponseEntity<?> getCategories() {
        return ResponseEntity.ok().body(ApiResponseDTO.<List<CategoryAdminResponse>>builder().result(categoryService.getAll()).build());

    }

}
