package com.clinic.clinic_system.services;

import com.clinic.clinic_system.entities.Appointment;

import java.util.List;

public interface AppointmentService {

    Appointment scheduleAppointment(Long patientId, Long doctorId, String appointmentTime);

    List<Appointment> getAllAppointments();

    Appointment updateAppointment(Long id, String appointmentTime);

    void deleteAppointment(Long id);
}