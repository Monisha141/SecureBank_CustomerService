package com.secureBank.entity;
import com.secureBank.enums.CustomerStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId ;

    @Column(nullable = false,length = 50)
    private String fullName;

    @Column(nullable = false,unique = true ,length = 50)
    private String email;

    @Column(nullable = false,length = 15,unique = true)
    private String mobileNumber;

    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
@Column(nullable = false)
    private CustomerStatus status;


    @PrePersist
    public void onCreate(){

        createdAt = LocalDateTime.now();
        status = CustomerStatus.Active;
    }



}
