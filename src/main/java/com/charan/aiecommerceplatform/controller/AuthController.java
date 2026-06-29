package com.charan.aiecommerceplatform.controller;

import com.charan.aiecommerceplatform.dto.LoginRequest;
import com.charan.aiecommerceplatform.dto.LoginResponse;
import com.charan.aiecommerceplatform.entity.User;
import com.charan.aiecommerceplatform.repository.UserRepository;
import com.charan.aiecommerceplatform.security.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    public AuthController(JwtUtil jwtUtil, UserRepository userRepository) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest loginRequest) {

        Optional<User> user = userRepository.findByEmail(loginRequest.getEmail());

        if (user.isEmpty()) {
            throw new RuntimeException("Invalid Email or Password");
        }

        if (!user.get().getPassword().equals(loginRequest.getPassword())) {
            throw new RuntimeException("Invalid Email or Password");
        }

        String token = jwtUtil.generateToken(user.get().getEmail());

        return new LoginResponse(token);
    }
}