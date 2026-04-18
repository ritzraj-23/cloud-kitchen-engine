package com.cloudkitchen.engine.service;

import com.cloudkitchen.engine.exception.DuplicateResourceException;
import com.cloudkitchen.engine.exception.InvalidCredentialsException;
import com.cloudkitchen.engine.model.enums.Role;
import com.cloudkitchen.engine.repository.UserRepository;
import com.cloudkitchen.engine.dto.request.LoginRequest;
import com.cloudkitchen.engine.dto.request.RegisterRequest;
import com.cloudkitchen.engine.model.User;
import com.cloudkitchen.engine.security.JwtTokenProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtProvider;
    private final AuthenticationManager authenticationManager;

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    public String register(RegisterRequest request) {

        String email = request.getEmail().toLowerCase().trim();

        if (userRepository.findByEmail(email).isPresent()) {
            throw new DuplicateResourceException("Email already exists!");
        }

        if (request.getRole() == Role.BRAND_MANAGER &&
                (request.getBrandId() == null || request.getBrandId().isBlank())) {
            throw new IllegalArgumentException("Brand ID is required for BRAND_MANAGER");
        }

        if (request.getRole() != Role.BRAND_MANAGER &&
                request.getBrandId() != null && !request.getBrandId().isBlank()) {
            throw new IllegalArgumentException("Brand ID should not be provided for this role");
        }

        User user = new User();
        user.setRole(request.getRole());
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setFullName(request.getFullName());

        if (request.getRole() == Role.BRAND_MANAGER) {
            user.setBrandId(request.getBrandId());
        }

        user.setCreatedAt(Instant.now());
        user.setActive(true);

        userRepository.save(user);

        return "New user saved with id:" + user.getId();
    }

    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(request.email().toLowerCase().trim())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid credentials"));

        if (!user.isActive()) {
            throw new InvalidCredentialsException("Account disabled");
        }

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        return jwtProvider.generateToken(user.getId(), user.getRole().name());
    }
}