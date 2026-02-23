package com.clinic.clinic_system.serviceImple;
import com.clinic.clinic_system.Repositories.PatientRepository;
import com.clinic.clinic_system.entities.Patient;
import com.clinic.clinic_system.services.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.clinic.clinic_system.exceptions.ResourceNotFoundException;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    @Override
    public List<Patient> getAllPatients() {
        // Only return patients not soft-deleted
        return patientRepository.findByDeletedFalse();
    }

    @Override
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient with ID " + id + " not found"));
    }

    @Override
    public Patient updatePatient(Long id, Patient patientRequest) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient with ID " + id + " not found"));

        patient.setFullNameEn(patientRequest.getFullNameEn());
        patient.setFullNameAr(patientRequest.getFullNameAr());
        patient.setEmail(patientRequest.getEmail());
        patient.setMobileNumber(patientRequest.getMobileNumber());
        patient.setDob(patientRequest.getDob());
        patient.setNationalId(patientRequest.getNationalId());
        patient.setAddress(patientRequest.getAddress());

        return patientRepository.save(patient);
    }

    @Override
    public void softDeletePatient(Long id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient with ID " + id + " not found"));

        patient.setDeleted(true);
        patientRepository.save(patient);
    }
}