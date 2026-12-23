
package org.example.hospital_management.service;

import org.example.hospital_management.entity.Appointment;
import org.example.hospital_management.entity.AppointmentStatus;
import org.example.hospital_management.entity.Doctor;
import org.example.hospital_management.entity.User;
import org.example.hospital_management.repository.AppointmentRepository;
import org.example.hospital_management.repository.DoctorRepository;
import org.example.hospital_management.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository,
            UserRepository userRepository) {

        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
    }

    public Appointment bookAppointment(
            String patientEmail,
            Long doctorId,
            LocalDateTime appointmentDateTime,
            String reason) {

        User patient = userRepository.findByEmail(patientEmail)
                .orElseThrow(() ->
                        new IllegalArgumentException("Patient not found"));

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Doctor not found"));

        if (!doctor.isActive()) {
            throw new IllegalArgumentException("Doctor is inactive");
        }

        if (appointmentDateTime == null ||
                !appointmentDateTime.isAfter(LocalDateTime.now())) {

            throw new IllegalArgumentException(
                    "Appointment must be in the future");
        }

        boolean slotBooked =
                appointmentRepository
                        .existsByDoctorIdAndAppointmentDateTimeAndStatus(
                                doctorId,
                                appointmentDateTime,
                                AppointmentStatus.booked
                        );

        if (slotBooked) {
            throw new IllegalStateException(
                    "Appointment slot already booked");
        }

        Appointment appointment = new Appointment();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDateTime(appointmentDateTime);
        appointment.setReason(reason);
        appointment.setStatus(AppointmentStatus.booked);

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getPatientAppointmentsByEmail(String email) {

        User patient = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("Patient not found"));

        return appointmentRepository.findByPatientId(patient.getId());
    }

    public Appointment cancelAppointment(Long id, String patientEmail) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Appointment not found"));

        if (!appointment.getPatient().getEmail().equals(patientEmail)) {
            throw new SecurityException(
                    "You cannot cancel this appointment");
        }

        if (appointment.getStatus() != AppointmentStatus.booked) {
            throw new IllegalStateException(
                    "Only booked appointments can be cancelled");
        }

        appointment.setStatus(AppointmentStatus.cancelled);

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getDoctorAppointmentsByEmail(String email) {

        Doctor doctor = doctorRepository.findByUserEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("Doctor not found"));

        return appointmentRepository.findByDoctorId(doctor.getId());
    }

    public Appointment completeAppointment(Long id, String doctorEmail) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Appointment not found"));

        if (!appointment.getDoctor().getUser().getEmail().equals(doctorEmail)) {
            throw new SecurityException(
                    "You cannot complete this appointment");
        }

        if (appointment.getStatus() != AppointmentStatus.booked) {
            throw new IllegalStateException(
                    "Only booked appointments can be completed");
        }

        appointment.setStatus(AppointmentStatus.completed);

        return appointmentRepository.save(appointment);
    }
}
