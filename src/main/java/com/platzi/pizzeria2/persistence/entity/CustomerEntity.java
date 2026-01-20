package com.platzi.pizzeria2.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customer")
public class CustomerEntity {
    @Id
    @Column(name = "id_customer",length = 15, nullable = false)
    private String idCustomer;

    @Column(nullable = false, length = 60, unique = true)
    private String name;

    @Column(nullable = false, length = 100)
    private String address;

    @Column(nullable = false, length = 50)
    private String email;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

}
