package com.clinic.clinic_system.Repositories;

import com.clinic.clinic_system.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}