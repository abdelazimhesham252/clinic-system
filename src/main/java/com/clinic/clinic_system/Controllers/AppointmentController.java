package com.clinic.clinic_system.Controllers;
import com.clinic.clinic_system.entities.Appointment;
import com.clinic.clinic_system.services.AppointmentService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointments")
@Validated
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/schedule")
    public Appointment scheduleAppointment( @RequestParam Long patientId,
                                             @RequestParam Long doctorId,
                                            @RequestParam String appointmentTime) {

        return appointmentService.scheduleAppointment(patientId, doctorId, appointmentTime);
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id,
                                         @RequestParam String appointmentTime) {

        return appointmentService.updateAppointment(id, appointmentTime);
    }

    @DeleteMapping("/{id}")
    public String deleteAppointment(@PathVariable Long id) {

        appointmentService.deleteAppointment(id);
        return "Appointment deleted successfully";
    }
}