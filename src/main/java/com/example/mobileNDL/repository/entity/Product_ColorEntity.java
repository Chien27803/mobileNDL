package com.example.mobileNDL.repository.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="product_color")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Product_ColorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="product_id")
    @JsonIgnore
    ProductEntity product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="color_id")
    @JsonBackReference
    ColorEntity color;

    @Column(name="stock")
    Integer stock;
    @Column(name="sold_count")
    Integer sold_count;
    @Column(name = "deleted", columnDefinition = "tinyint(1)")
    Boolean deleted;

    //image
    @OneToMany(mappedBy = "product_color")
    @JsonManagedReference
    List<ImageEntity> images = new ArrayList<>();

    //productOrder
    @OneToMany(mappedBy = "product_color")
    List<ProductOrderEntity> product_order = new ArrayList<>();
    //product_shoppingcart
    @OneToMany(mappedBy = "product_color")
    List<ProductShoppingCartEntity> product_shopping_cart = new ArrayList<>();

}
