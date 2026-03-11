package com.example.mobileNDL.repository.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name="email")
    String email;
    @Column(name="username")
    String username;
    @Column(name="password")
    String password;
    @Column(name="avatar")
    String avatar;
    @Column(name="phone")
    String phone;
    @Column(name = "status",  columnDefinition = "tinyint(1)")
    Boolean status;
    @Column(name = "deleted", columnDefinition = "tinyint(1)")
    Boolean deleted;
    // role
    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE})
    @JoinTable(name = "user_role",
            joinColumns = @JoinColumn(name = "user_id", nullable = false),
            inverseJoinColumns = @JoinColumn(name = "role_id", nullable = false))
    @JsonManagedReference
    List<RoleEntity> roles = new ArrayList<>();
    //shopping cart
    @OneToOne(fetch = FetchType.LAZY,mappedBy = "user")
    @JsonManagedReference
    ShoppingCartEntity shoppingCart;
    //voucher
    @OneToMany(mappedBy = "user")
    @JsonManagedReference
    List<VoucherEntity>  vouchers = new ArrayList<>();
    // address
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    List<UserAddressEntity> addresses = new ArrayList<>();
    //order
    @OneToMany(mappedBy = "user")
    @JsonIgnore
    List<OrderEntity> orders = new ArrayList<>();
    //feedback
    @OneToMany(mappedBy = "user")
    List<FeedBackEntity> feedBacks = new ArrayList<>();
    //appointment
    @OneToMany(mappedBy = "user")
    List<AppointmentEntity> appointments = new ArrayList<>();


}
