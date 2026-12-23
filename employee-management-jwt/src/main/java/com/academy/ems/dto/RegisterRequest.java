package com.academy.ems.dto;

import com.academy.ems.entity.Role;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record RegisterRequest(
    @NotBlank String employeeCode,
    @NotBlank String fullName,
    @Email @NotBlank String email,
    @Size(min = 6) String password,
    @NotBlank String department,
    @NotBlank String designation,
    @NotNull LocalDate joiningDate,
    @NotNull @DecimalMin("0.00") BigDecimal salary,
    Role role
) {}
