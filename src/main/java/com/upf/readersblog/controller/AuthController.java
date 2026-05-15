package com.upf.readersblog.controller;

import com.upf.readersblog.dto.auth.AuthResponse;
import com.upf.readersblog.dto.auth.LoginRequest;
import com.upf.readersblog.dto.auth.RegisterRequest;
import com.upf.readersblog.dto.user.UserProfileDto;
import com.upf.readersblog.service.AuthService;
import com.upf.readersblog.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @GetMapping("/me")
    public UserProfileDto currentUser() {
        return userService.getCurrentProfile();
    }
}
