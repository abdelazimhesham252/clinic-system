package com.clinic.clinic_system.serviceImple;

import com.clinic.clinic_system.AppLogger;
import com.clinic.clinic_system.Repositories.AppointmentRepository;
import com.clinic.clinic_system.Repositories.DoctorRepository;
import com.clinic.clinic_system.Repositories.PatientRepository;
import com.clinic.clinic_system.entities.Appointment;
import com.clinic.clinic_system.entities.Doctor;
import com.clinic.clinic_system.entities.Patient;
import com.clinic.clinic_system.jwt.AuthController;
import com.clinic.clinic_system.notifications.NotificationService;
import com.clinic.clinic_system.services.AppointmentService;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.clinic.clinic_system.exceptions.ResourceNotFoundException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@   Service
public class AppointmentServiceImpl implements AppointmentService {

    private static final Logger logger = AppLogger.getLogger(AppointmentServiceImpl.class);

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final NotificationService notificationService;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  PatientRepository patientRepository,
                                  DoctorRepository doctorRepository,
                                  NotificationService notificationService) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.notificationService = notificationService;
    }

    @Override
    public Appointment scheduleAppointment(Long patientId, Long doctorId, String appointmentTime) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient with ID " + patientId + " not found"));

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor with ID " + doctorId + " not found"));

        LocalDateTime time = LocalDateTime.parse(appointmentTime);

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentTime(time);

        notificationService.sendAppointmentNotification(
                patient.getFullNameEn(),
                doctor.getNameEn(),
                time.toString()
        );

        Appointment saved = appointmentRepository.save(appointment);

        logger.info("Appointment created successfully: {}", saved.getId());

        return saved;
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @Override
    public Appointment updateAppointment(Long id, String appointmentTime) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment with ID " + id + " not found"));

        appointment.setAppointmentTime(LocalDateTime.parse(appointmentTime));

        Appointment updated = appointmentRepository.save(appointment);

        logger.info("Appointment updated: {}", updated.getId());

        return updated;
    }

    @Override
    public void deleteAppointment(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment with ID " + id + " not found"));

        appointmentRepository.delete(appointment);

        logger.info("Appointment deleted: {}", id);
    }
}