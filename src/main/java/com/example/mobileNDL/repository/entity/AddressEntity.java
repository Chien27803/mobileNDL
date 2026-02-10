package com.example.mobileNDL.repository.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="address")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AddressEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    Long id;
    @Column(name="ward_id")
    Long wardId;
    @Column(name="city_id")
    Long cityId;
    @Column(name="detail")
    String detail;
    // user_address
    @OneToMany(mappedBy = "address", fetch = FetchType.LAZY)
    List<UserAddressEntity> userAddresses = new ArrayList<>();
    // order
    @OneToOne(mappedBy = "address")
    OrderEntity order;
}
