package com.example.mobileNDL.repository.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name="product_order")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductOrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="order_id")
    OrderEntity order;

    @Column(name="quantity")
    Integer quantity;

    @Column(name = "price")
    Float price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="product_color_id")
    Product_ColorEntity product_color;
}
