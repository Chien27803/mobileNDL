package com.example.mobileNDL.repository.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="attribute")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AttributeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(name= "code")
    String code;
    @Column(name="name")
    String name;
    @Column(name="description")
    String description;
    @Column(name = "deleted", columnDefinition = "tinyint(1)")
    Boolean deleted;
    @OneToMany(mappedBy = "attribute")
    List<ProductAttributeEntity> productAttributes = new ArrayList<>();
}
