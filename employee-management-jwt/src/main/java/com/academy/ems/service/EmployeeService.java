package com.academy.ems.service;

import com.academy.ems.dto.EmployeeRequest;
import com.academy.ems.dto.EmployeeResponse;
import com.academy.ems.entity.Employee;
import com.academy.ems.repository.EmployeeRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;
    private final PasswordEncoder encoder;

    public EmployeeService(EmployeeRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public EmployeeResponse create(EmployeeRequest req) {
        if (repo.existsByEmail(req.email())) {
            throw new IllegalArgumentException("Email already exists");
        }
        if (repo.existsByEmployeeCode(req.employeeCode())) {
            throw new IllegalArgumentException("Employee code already exists");
        }
        if (req.password() == null || req.password().length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters");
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
        emp.setRole(req.role());
        emp.setActive(true);

        return toResponse(repo.save(emp));
    }

    public List<EmployeeResponse> findAll() {
        return repo.findAll().stream().map(this::toResponse).toList();
    }

    public EmployeeResponse findById(Long id) {
        Employee emp = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Employee not found: " + id));
        return toResponse(emp);
    }

    public EmployeeResponse findMe(String email) {
        Employee emp = repo.findByEmail(email)
                .orElseThrow(() -> new NoSuchElementException("Employee not found"));
        return toResponse(emp);
    }

    public EmployeeResponse update(Long id, EmployeeRequest req) {
        Employee emp = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Employee not found: " + id));

        String normalizedEmail = req.email().trim().toLowerCase();
        String normalizedCode = req.employeeCode().trim();

        if (!emp.getEmail().equals(normalizedEmail) && repo.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("Email already exists");
        }
        if (!emp.getEmployeeCode().equals(normalizedCode) && repo.existsByEmployeeCode(normalizedCode)) {
            throw new IllegalArgumentException("Employee code already exists");
        }

        emp.setEmployeeCode(normalizedCode);
        emp.setFullName(req.fullName().trim());
        emp.setEmail(normalizedEmail);
        emp.setDepartment(req.department().trim());
        emp.setDesignation(req.designation().trim());
        emp.setJoiningDate(req.joiningDate());
        emp.setSalary(req.salary());
        emp.setRole(req.role());
        if (req.password() != null && !req.password().isBlank()) {
            emp.setPasswordHash(encoder.encode(req.password()));
        }

        return toResponse(repo.save(emp));
    }

    public EmployeeResponse deactivate(Long id) {
        Employee emp = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Employee not found: " + id));
        emp.setActive(false);
        return toResponse(repo.save(emp));
    }

    private EmployeeResponse toResponse(Employee e) {
        return new EmployeeResponse(
                e.getId(), e.getEmployeeCode(), e.getFullName(), e.getEmail(),
                e.getDepartment(), e.getDesignation(), e.getJoiningDate(),
                e.getSalary(), e.getRole(), e.isActive()
        );
    }
}
