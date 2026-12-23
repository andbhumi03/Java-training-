
package org.example.hospital_management.config;

import org.example.hospital_management.security.JwtAuthenticationFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public FilterRegistrationBean<JwtAuthenticationFilter> jwtFilterRegistration(
            JwtAuthenticationFilter filter) {

        FilterRegistrationBean<JwtAuthenticationFilter> registration =
                new FilterRegistrationBean<>(filter);

        registration.setEnabled(false);
        return registration;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .httpBasic(basic -> basic.disable())
                .formLogin(form -> form.disable())
                .logout(logout -> logout.disable())

                .authorizeHttpRequests(auth -> auth

                        // Login and registration
                        .requestMatchers(
                                "/api/auth/register",
                                "/api/auth/login"
                        ).permitAll()

                        // Doctor APIs
                        .requestMatchers(HttpMethod.POST, "/api/doctors")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/doctors/**")
                        .authenticated()

                        // Patient appointment APIs
                        .requestMatchers(HttpMethod.POST, "/api/appointments")
                        .hasRole("PATIENT")

                        .requestMatchers(HttpMethod.GET, "/api/appointments/my")
                        .hasRole("PATIENT")

                        .requestMatchers(HttpMethod.PATCH, "/api/appointments/*/cancel")
                        .hasRole("PATIENT")

                        // Doctor appointment APIs
                        .requestMatchers(HttpMethod.GET, "/api/appointments/doctor/my")
                        .hasRole("DOCTOR")

                        .requestMatchers(HttpMethod.PATCH, "/api/appointments/*/complete")
                        .hasRole("DOCTOR")

                        // Other admin APIs
                        .requestMatchers("/api/admin/**")
                        .hasRole("ADMIN")

                        .anyRequest().authenticated()
                )

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}
