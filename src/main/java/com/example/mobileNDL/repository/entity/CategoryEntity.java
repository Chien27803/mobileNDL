package com.example.mobileNDL.repository.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="category")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(name = "parent_id")
    Long parentId;
    @Column(name="name")
    String name;
    @Column(name = "deleted", columnDefinition = "tinyint(1)")
    Boolean deleted;
    @OneToMany(mappedBy = "category")
    List<ProductEntity> products = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        this.deleted = false;
        if (this.parentId == null) this.parentId = 0L;
    }

}
