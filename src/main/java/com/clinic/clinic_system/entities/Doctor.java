package com.clinic.clinic_system.entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "doctors")
public class Doctor {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "English name is required")
    @Size(min = 3, message = "English name must be more than 3 characters")
    private String nameEn;


    @NotBlank(message = "Arabic name is required")
    @Size(min = 3, message = "Arabic name must be more than 3 characters")
    private String nameAr;

    @NotBlank(message = "Specialty is required")
    @Size(min = 3, message = "Specialty must be more than 3 characters")
    private String specialty;

    @Min(value = 0, message = "Years of experience cannot be negative")
    private int yearsOfExperience;

    @Min(value = 1, message = "Consultation duration must be at least 1 minute")
    private int consultationDuration; // in minutes
}