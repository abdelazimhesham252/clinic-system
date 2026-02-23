package com.clinic.clinic_system.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Table(name = "patients")
    public class Patient {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

    @NotBlank(message = "Full name (English) is required")
     @Size(min = 3, message = "Full name (English) must be more than 3 characters")
        private String fullNameEn;

    @NotBlank(message = "Full name (Arabic) is required")
    @Size(max = 100, message = "Full name (Arabic) must be more than 3 characters")
        private String fullNameAr;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Column(unique = true)
        private String email;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "\\+?\\d{10,15}", message = "Mobile number must be valid and include 10-15 digits")
        private String mobileNumber;

    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
        private LocalDate dob;

    @NotBlank(message = "National ID is required")
    @Size(max = 20, message = "National ID must be less than 20 characters")
    @Column(unique = true)
        private String nationalId;

    @NotBlank(message = "Address is required")
    @Size(max = 200, message = "Address must be less than 200 characters")
        private String address;

        private boolean deleted = false;
}
