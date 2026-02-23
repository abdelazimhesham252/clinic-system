package com.clinic.clinic_system.Repositories;

import com.clinic.clinic_system.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}