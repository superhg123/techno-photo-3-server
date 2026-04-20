package com.zinnith.technophoto.presentation.controller;

import com.zinnith.technophoto.presentation.request.LoginRequest;
import com.zinnith.technophoto.presentation.request.RegisterRequest;
import com.zinnith.technophoto.presentation.response.RegisterResponse;
import com.zinnith.technophoto.presentation.response.TokenResponse;
import com.zinnith.technophoto.service.interfaces.AuthService;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/v1/auth")
@RestController
@CrossOrigin
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<@NonNull TokenResponse> iniciarSesion(@RequestBody LoginRequest request) {
        TokenResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/signup")
    public ResponseEntity<@NonNull RegisterResponse> registrarUsuario(@RequestBody RegisterRequest request) {
        RegisterResponse response = authService.registrar(request);
        return ResponseEntity.ok(response);
    }
}
