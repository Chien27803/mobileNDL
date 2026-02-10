package com.example.mobileNDL.repository.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="product")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @JoinColumn(name="category_id",nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    CategoryEntity category;
    @Column(name="name")
    String name;
    @Column(name="slug")
    String slug;
    @Column(name="price")
    Float price;
    @Column(name="quantity")
    Integer quantity;
    @Column(name="description")
    String description;
    @Column(name = "deleted", columnDefinition = "tinyint(1)")
    Boolean deleted;
    @OneToMany(mappedBy = "product")
    List<Product_ColorEntity> product_colors = new ArrayList<>();
    // product_discount
    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    List<ProductDiscountEntity> productDiscounts = new ArrayList<>();
    //product_attribute
    @OneToMany(mappedBy = "product")
    List<ProductAttributeEntity> productAttributes = new ArrayList<>();
    //feedback
    @OneToMany(mappedBy = "product")
    List<FeedBackEntity> feedBacks = new ArrayList<>();
}
