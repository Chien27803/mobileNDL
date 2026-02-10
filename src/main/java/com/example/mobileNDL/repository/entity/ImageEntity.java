package com.example.mobileNDL.repository.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name="image")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ImageEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name="src")
    String src;
    @Column(name = "is_main", columnDefinition = "tinyint(1)")
    Boolean isMain;
    @Column(name = "deleted", columnDefinition = "tinyint(1)")
    Boolean deleted;

    //product_color
    @ManyToOne(fetch = FetchType.LAZY)
    @JsonBackReference
    @JoinColumn(name="product_color_id")
    Product_ColorEntity product_color;

}
