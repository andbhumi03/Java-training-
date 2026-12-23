
package org.example.hospital_management.service;

import org.example.hospital_management.entity.Doctor;
import org.example.hospital_management.entity.Role;
import org.example.hospital_management.entity.User;
import org.example.hospital_management.repository.DoctorRepository;
import org.example.hospital_management.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DoctorService(
            DoctorRepository doctorRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Doctor addDoctor(
            String email,
            String password,
            String name,
            String specialization,
            BigDecimal consultationFee) {

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Email already registered");
        }

        if (consultationFee == null ||
                consultationFee.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Consultation fee cannot be negative");
        }

        User user = new User(
                email,
                passwordEncoder.encode(password),
                Role.doctor
        );

        User savedUser = userRepository.save(user);

        Doctor doctor = new Doctor();

        doctor.setUser(savedUser);
        doctor.setName(name);
        doctor.setSpecialization(specialization);
        doctor.setConsultationFee(consultationFee);
        doctor.setActive(true);

        return doctorRepository.save(doctor);
    }
}
