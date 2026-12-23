
package org.example.hospital_management.controller;

import org.example.hospital_management.entity.Doctor;
import org.example.hospital_management.repository.DoctorRepository;
import org.example.hospital_management.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorRepository doctorRepository;
    private final DoctorService doctorService;

    public DoctorController(
            DoctorRepository doctorRepository,
            DoctorService doctorService) {

        this.doctorRepository = doctorRepository;
        this.doctorService = doctorService;
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .filter(Doctor::isActive)
                .toList();
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {

        return doctorRepository.findById(id)
                .filter(Doctor::isActive)
                .orElseThrow(() ->
                        new IllegalArgumentException("Doctor not found"));
    }

    @PostMapping
    public Doctor addDoctor(@RequestBody DoctorRequest request) {

        return doctorService.addDoctor(
                request.email(),
                request.password(),
                request.name(),
                request.specialization(),
                request.consultationFee()
        );
    }

    public record DoctorRequest(
            String email,
            String password,
            String name,
            String specialization,
            BigDecimal consultationFee
    ) {}
}
