package com.example.mobileNDL.repository;


import com.example.mobileNDL.repository.entity.CategoryEntity;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.util.Optional;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {
    Optional<CategoryEntity> findById(Long id);
    CategoryEntity findByName(String name);

    @Query(value = "select * from category where id = :id and deleted = 0",
            nativeQuery = true)
    Optional<CategoryEntity> findCategoryById(@Param("id") Long id);

}
