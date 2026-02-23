package com.clinic.clinic_system.services;

import com.clinic.clinic_system.entities.Patient;

import java.util.List;

public interface PatientService {

    Patient createPatient(Patient patient);

    List<Patient> getAllPatients();

    Patient getPatientById(Long id);

    Patient updatePatient(Long id, Patient patientRequest);

    void softDeletePatient(Long id);
}