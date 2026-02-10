package com.example.mobileNDL.repository.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name="product_attribute")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductAttributeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    //product
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="product_id")
    ProductEntity product;
    //attribute
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="attribute_id")
    AttributeEntity attribute;
}
