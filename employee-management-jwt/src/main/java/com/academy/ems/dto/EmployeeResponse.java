package com.academy.ems.dto;

import com.academy.ems.entity.Role;
import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeResponse(
    Long id,
    String employeeCode,
    String fullName,
    String email,
    String department,
    String designation,
    LocalDate joiningDate,
    BigDecimal salary,
    Role role,
    boolean active
) {}
