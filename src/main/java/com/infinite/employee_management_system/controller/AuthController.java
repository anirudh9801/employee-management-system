package com.infinite.employee_management_system.controller;

import com.infinite.employee_management_system.dto.LoginRequestDTO;
import com.infinite.employee_management_system.security.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;
    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequestDTO requestDTO){
        String token = authService.login(requestDTO.getEmail(), requestDTO.getPassword());
        return ResponseEntity.ok(token);
    }
}
