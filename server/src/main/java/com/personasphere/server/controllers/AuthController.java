package com.personasphere.server.controllers;

import com.personasphere.server.dto.auth.RegisterRequest;
import com.personasphere.server.models.User;
import com.personasphere.server.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.personasphere.server.dto.auth.LoginRequest;

@RestController // Marks this as a controller for REST APIs.
@RequestMapping("/api/auth") // All endpoints in this class will start with /api/auth
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register") // Handles POST requests to /api/auth/register
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest registerRequest) {
        User newUser = authService.registerUser(
                registerRequest.getUsername(),
                registerRequest.getEmail(),
                registerRequest.getPassword());
        return ResponseEntity.ok(newUser); // Sends back the new user object as JSON.
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody LoginRequest loginRequest) {
        String response = authService.loginUser(loginRequest.getEmail(), loginRequest.getPassword());
        return ResponseEntity.ok(response);
    }
}