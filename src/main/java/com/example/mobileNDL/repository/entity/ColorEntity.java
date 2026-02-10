package com.example.mobileNDL.repository.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="color")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ColorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(name="name")
    String name;
    @Column(name="code")
    String code;
    @Column(name = "deleted", columnDefinition = "tinyint(1)")
    Boolean deleted;
    @OneToMany(mappedBy = "color")
    @JsonManagedReference
    List<Product_ColorEntity> product_colors = new ArrayList<>();
}
