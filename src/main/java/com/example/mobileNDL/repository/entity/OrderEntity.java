package com.example.mobileNDL.repository.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrderEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    Long id;
    //user
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id",nullable = false)
    UserEntity user;
    //address
    @OneToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "address_id", unique = true, nullable = false)
    AddressEntity address;
    // payment
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "payment_id")
    PaymentEntity payment;
    @Column(name="time")
    LocalDateTime time;
    @Column(name="status")
    String status;
    @Column(name="total")
    Float total;

    //product_color
    @OneToMany(mappedBy = "order")
    List<ProductOrderEntity> product_order = new ArrayList<>();




}
