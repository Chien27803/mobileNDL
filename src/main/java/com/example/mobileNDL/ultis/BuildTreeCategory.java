package com.example.mobileNDL.ultis;

import com.example.mobileNDL.model.response.admin.CategoryAdminResponse;
import com.example.mobileNDL.repository.entity.CategoryEntity;

import java.util.ArrayList;
import java.util.List;

public class BuildTreeCategory {
    public static List<CategoryAdminResponse> treeCategory(List<CategoryEntity> categoryEntities, Long parentId) {
        List<CategoryAdminResponse> result = new ArrayList<>();
        for(CategoryEntity categoryEntity : categoryEntities){
            if(categoryEntity.getParentId().equals(parentId)) {
                CategoryAdminResponse node = CategoryAdminResponse.builder()
                        .id(categoryEntity.getId())
                        .name(categoryEntity.getName())
                        .deleted(categoryEntity.getDeleted())
                        .parentId(categoryEntity.getParentId())
                        .children(treeCategory(categoryEntities, categoryEntity.getId()))
                        .build();
                result.add(node);
            }

        }
        return result;

    }
}
