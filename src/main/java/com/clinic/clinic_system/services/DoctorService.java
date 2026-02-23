package com.clinic.clinic_system.services;

import com.clinic.clinic_system.entities.Doctor;

import java.util.List;

public interface DoctorService {

    Doctor createDoctor(Doctor doctor);

    List<Doctor> getAllDoctors();

    Doctor getDoctorById(Long id);

    Doctor updateDoctor(Long id, Doctor doctorRequest);

    void deleteDoctor(Long id);
}