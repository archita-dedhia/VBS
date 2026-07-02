package com.vbs.demo.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity //jpa ke ander
@Data // geter and setter lombok
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    @Column(nullable = false, unique = true)
    String username;
    @Column(nullable = false)
    String password;
    @Column(nullable = false, unique = true)
    String email;
    @Column(nullable = false)
    String name;
    @Column(nullable = false)
    String role;
    @Column(nullable = false)
    double balance;
    @Column(nullable = false, unique = true, length = 12)
    String accountNumber;
    
    @PrePersist
    public void generateAccountNumber() {
        // Generate a random 12-digit account number starting with 100
        long randomNum = (long) (Math.random() * 900000000L) + 1000000000L;
        this.accountNumber = "100" + String.valueOf(randomNum).substring(0, 9);
    }
}
