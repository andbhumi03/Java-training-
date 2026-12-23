package com.academy.ems.service;

import com.academy.ems.dto.AuthResponse;
import com.academy.ems.dto.LoginRequest;
import com.academy.ems.dto.RegisterRequest;
import com.academy.ems.entity.Employee;
import com.academy.ems.entity.Role;
import com.academy.ems.repository.EmployeeRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final EmployeeRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthService(EmployeeRepository repo, PasswordEncoder encoder, JwtService jwtService) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest req) {
        if (repo.existsByEmail(req.email())) {
            throw new IllegalArgumentException("Email already registered");
        }
        if (repo.existsByEmployeeCode(req.employeeCode())) {
            throw new IllegalArgumentException("Employee code already exists");
        }

        Employee emp = new Employee();
        emp.setEmployeeCode(req.employeeCode().trim());
        emp.setFullName(req.fullName().trim());
        emp.setEmail(req.email().trim().toLowerCase());
        emp.setPasswordHash(encoder.encode(req.password()));
        emp.setDepartment(req.department().trim());
        emp.setDesignation(req.designation().trim());
        emp.setJoiningDate(req.joiningDate());
        emp.setSalary(req.salary());
        emp.setRole(Role.EMPLOYEE);
        emp.setActive(true);

        Employee saved = repo.save(emp);
        return new AuthResponse(jwtService.generateToken(saved), saved.getEmail(), saved.getRole().name());
    }

    public AuthResponse login(LoginRequest req) {
        Employee emp = repo.findByEmail(req.email().trim().toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!emp.isActive()) {
            throw new IllegalArgumentException("Account is deactivated");
        }
        if (!encoder.matches(req.password(), emp.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        return new AuthResponse(jwtService.generateToken(emp), emp.getEmail(), emp.getRole().name());
    }
}
