package com.example.mobileNDL.repository.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name="product_shoppingcart")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductShoppingCartEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(name="quantity")
    Integer quantity;
    //product_color
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="product_color_id")
    Product_ColorEntity  product_color;
    //shoppingcart
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="shoppingcart_id")
    ShoppingCartEntity shoppingcart;

}
