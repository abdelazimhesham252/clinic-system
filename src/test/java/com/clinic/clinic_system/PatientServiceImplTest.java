package com.clinic.clinic_system;

import com.clinic.clinic_system.Repositories.PatientRepository;
import com.clinic.clinic_system.entities.Patient;
import com.clinic.clinic_system.exceptions.ResourceNotFoundException;
import com.clinic.clinic_system.serviceImple.PatientServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PatientServiceImplTest {

    @InjectMocks
    private PatientServiceImpl patientService;

    @Mock
    private PatientRepository patientRepository;

    private Patient patient;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        patient = new Patient();
        patient.setId(1L);
        patient.setFullNameEn("John Doe");
        patient.setFullNameAr("جين دو");
        patient.setEmail("test@gmail.com");
        patient.setMobileNumber("0123456789");
        patient.setDob(LocalDate.of(1990, 1, 1));
        patient.setNationalId("123456789");
        patient.setAddress("123 Street, Cairo");
        patient.setDeleted(false);
    }

    @Test
    void testCreatePatient() {
        when(patientRepository.save(any(Patient.class))).thenReturn(patient);

        Patient created = patientService.createPatient(patient);

        assertNotNull(created);
        assertEquals("John Doe", created.getFullNameEn());
        verify(patientRepository, times(1)).save(patient);
    }

    @Test
    void testGetAllPatients() {
        when(patientRepository.findByDeletedFalse()).thenReturn(List.of(patient));

        List<Patient> patients = patientService.getAllPatients();

        assertEquals(1, patients.size());
        verify(patientRepository, times(1)).findByDeletedFalse();
    }

    @Test
    void testGetPatientById_Success() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));

        Patient result = patientService.getPatientById(1L);

        assertNotNull(result);
        assertEquals("John Doe", result.getFullNameEn());
    }

    @Test
    void testGetPatientById_NotFound() {
        when(patientRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> patientService.getPatientById(1L));
    }

    @Test
    void testUpdatePatient() {
        Patient updateRequest = new Patient();
        updateRequest.setFullNameEn("Jane Doe");
        updateRequest.setFullNameAr("جين دو");
        updateRequest.setEmail("jane@example.com");
        updateRequest.setMobileNumber("0987654321");
        updateRequest.setDob(LocalDate.of(1992, 2, 2));
        updateRequest.setNationalId("987654321");
        updateRequest.setAddress("456 Street, City");

        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(patientRepository.save(any(Patient.class))).thenReturn(updateRequest);

        Patient updated = patientService.updatePatient(1L, updateRequest);

        assertEquals("Jane Doe", updated.getFullNameEn());
        assertEquals("987654321", updated.getNationalId());
        verify(patientRepository, times(1)).save(patient);
    }

    @Test
    void testSoftDeletePatient() {
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(patientRepository.save(any(Patient.class))).thenReturn(patient);

        patientService.softDeletePatient(1L);

        assertTrue(patient.isDeleted());
        verify(patientRepository, times(1)).save(patient);
    }

    @Test
    void testSoftDeletePatient_NotFound() {
        when(patientRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> patientService.softDeletePatient(1L));
    }
}