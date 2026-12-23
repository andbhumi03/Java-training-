
package org.example.hospital_management.controller;

import org.example.hospital_management.entity.Appointment;
import org.example.hospital_management.service.AppointmentService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // Patient books an appointment
    @PostMapping
    public Appointment bookAppointment(
            @RequestBody AppointmentRequest request,
            Authentication authentication) {

        return appointmentService.bookAppointment(
                authentication.getName(),
                request.doctorId(),
                request.appointmentDateTime(),
                request.reason()
        );
    }

    // Patient views own appointments
    @GetMapping("/my")
    public List<Appointment> getMyAppointments(
            Authentication authentication) {

        return appointmentService.getPatientAppointmentsByEmail(
                authentication.getName()
        );
    }

    // Patient cancels own appointment
    @PatchMapping("/{id}/cancel")
    public Appointment cancelAppointment(
            @PathVariable Long id,
            Authentication authentication) {

        return appointmentService.cancelAppointment(
                id,
                authentication.getName()
        );
    }

    // Doctor views assigned appointments
    @GetMapping("/doctor/my")
    public List<Appointment> getDoctorAppointments(
            Authentication authentication) {

        return appointmentService.getDoctorAppointmentsByEmail(
                authentication.getName()
        );
    }

    // Doctor marks assigned appointment completed
    @PatchMapping("/{id}/complete")
    public Appointment completeAppointment(
            @PathVariable Long id,
            Authentication authentication) {

        return appointmentService.completeAppointment(
                id,
                authentication.getName()
        );
    }

    public record AppointmentRequest(
            Long doctorId,
            LocalDateTime appointmentDateTime,
            String reason
    ) {}
}
