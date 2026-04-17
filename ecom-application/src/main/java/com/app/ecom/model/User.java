package com.app.ecom.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity(name = "user_table")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//it will generate unique value for id field,irrespective of whether its passed or not
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole role= UserRole.CUSTOMER;

    //creating one to one relationship between user and address,linking user entity to address using id as the field
    //cascade- means propogating all ops in user to address , if user saved address also saved, user deleted address also deleted
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "address_id", referencedColumnName = "id")
    private Address address;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;


}
