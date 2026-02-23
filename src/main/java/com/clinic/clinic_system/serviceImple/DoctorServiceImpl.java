package com.clinic.clinic_system.serviceImple;

import com.clinic.clinic_system.Repositories.DoctorRepository;
import com.clinic.clinic_system.entities.Doctor;
import com.clinic.clinic_system.exceptions.ResourceNotFoundException;
import com.clinic.clinic_system.services.DoctorService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public Doctor createDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    @Override
    @Cacheable("doctors")
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor with ID " + id + " not found"));
    }

    @Override
    @CacheEvict(value = "doctors", allEntries = true)
    public Doctor updateDoctor(Long id, Doctor doctorRequest) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor with ID " + id + " not found"));

        doctor.setNameEn(doctorRequest.getNameEn());
        doctor.setNameAr(doctorRequest.getNameAr());
        doctor.setSpecialty(doctorRequest.getSpecialty());
        doctor.setYearsOfExperience(doctorRequest.getYearsOfExperience());
        doctor.setConsultationDuration(doctorRequest.getConsultationDuration());

        return doctorRepository.save(doctor);
    }

    @Override
    @CacheEvict(value = "doctors", allEntries = true)
    public void deleteDoctor(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor with ID " + id + " not found"));

        doctorRepository.delete(doctor);
    }
}