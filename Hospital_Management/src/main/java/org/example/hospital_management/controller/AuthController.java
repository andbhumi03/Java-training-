package org.example.hospital_management.controller;

import org.example.hospital_management.dto.RegisterRequest;
import org.example.hospital_management.dto.RegisterResponse;
import org.example.hospital_management.service.UserService;
import org.example.hospital_management.entity.User;
import org.springframework.web.bind.annotation.*;
import org.example.hospital_management.dto.LoginRequest;
import org.example.hospital_management.dto.AuthResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        User user = userService.login(
                request.getEmail(),
                request.getPassword()
        );

        String token = userService.generateToken(user);

        return new AuthResponse(
                token,
                user.getEmail(),
                user.getRole().name()
        );
    }
    @GetMapping("/profile")
    public String profile() {
        return "You are successfully authenticated!";
    }

    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest request) {

        User user = userService.registerPatient(
                request.getEmail(),
                request.getPassword()
        );

        return new RegisterResponse(
                "Patient registered successfully",
                user.getEmail()
        );

    }
}