package com.clinic.clinic_system.jwt;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Setter
@Getter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)

    private String username;

    private String password;

    private String role; // e.g., "ROLE_ADMIN" or "ROLE_USER"

    // Getters & Setters

}
