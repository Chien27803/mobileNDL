package com.example.mobileNDL.controller.admin;

import com.example.mobileNDL.model.request.admin.CategoryAdminRequest;
import com.example.mobileNDL.model.response.ApiResponseDTO;
import com.example.mobileNDL.model.response.admin.CategoryAdminResponse;
import com.example.mobileNDL.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/category")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@Tag(name = "Admin Category", description = "API quản lý danh mục cho admin")
public class CategoryController {
    CategoryService categoryService;
    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Tạo danh mục mới",
            description = "API tạo danh mục dành cho ADMIN")
    public ResponseEntity<?> createCategory(@RequestBody CategoryAdminRequest categoryRequest) {
        categoryService.create(categoryRequest);

        return ResponseEntity.ok().body(ApiResponseDTO.<Void>builder()
                        .message("Tạo danh mục thành công")
                .build()
        );

    }
    @GetMapping("/filter-by-id")
    public ResponseEntity<?> findCategoryById(@RequestParam Long id){

        return ResponseEntity.ok().body(ApiResponseDTO.<CategoryAdminResponse>builder()
                        .result(categoryService.getById(id))
                .build()
        );
    }
    @PatchMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Cập nhật danh mục")
    public ResponseEntity<?> updateCategory(@PathVariable Long id,@RequestBody CategoryAdminRequest categoryRequest){
        categoryService.update(id,categoryRequest);
        return ResponseEntity.ok().body(ApiResponseDTO.<Void>builder().message("Update danh mục thành công").build());

    }
}
