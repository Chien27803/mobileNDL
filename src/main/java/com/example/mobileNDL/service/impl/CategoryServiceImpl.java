package com.example.mobileNDL.service.impl;

import com.example.mobileNDL.model.request.admin.CategoryAdminRequest;
import com.example.mobileNDL.model.response.admin.CategoryAdminResponse;
import com.example.mobileNDL.repository.CategoryRepository;
import com.example.mobileNDL.repository.entity.CategoryEntity;
import com.example.mobileNDL.service.CategoryService;
import com.example.mobileNDL.ultis.BuildTreeCategory;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    CategoryRepository categoryRepository;


    @Override
    public List<CategoryAdminResponse> getAll() {
        List<CategoryEntity> categoryEntities = categoryRepository.findAll();

        return BuildTreeCategory.treeCategory(categoryEntities,0L);
    }

    @Override
    public CategoryAdminResponse getById(Long id) {
        CategoryEntity categoryEntity= categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Category Not Found"));
        return CategoryAdminResponse.builder()
                .id(categoryEntity.getId())
                .name(categoryEntity.getName())
                .parentId(categoryEntity.getParentId())

                .deleted(categoryEntity.getDeleted())
                .build();
    }

    @Override
    public void delete(Long id) {

    }

    @Override
    public void create(CategoryAdminRequest data) {
        CategoryEntity resultFindByName = categoryRepository.findByName(data.getName());
        if (resultFindByName != null) {
            throw new RuntimeException("Category đã tồn tại");
        }else {
            CategoryEntity categoryEntity = CategoryEntity.builder()
                    .name(data.getName())
                    .parentId(data.getParentId())
                    .deleted(false)
                    .build();
            categoryRepository.save(categoryEntity);

        }

    }

    @Override
    public void update(Long id, CategoryAdminRequest data) {
        CategoryEntity categoryEntity = categoryRepository.findCategoryById(id).orElseThrow(()-> new RuntimeException("Category Not Found"));
        if(categoryEntity!=null){
            categoryEntity.setName(data.getName());
            categoryRepository.save(categoryEntity);
        }


    }
}
