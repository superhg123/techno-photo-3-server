package com.zinnith.technophoto.service.interfaces;

import com.zinnith.technophoto.presentation.request.LoginRequest;
import com.zinnith.technophoto.presentation.request.RegisterRequest;
import com.zinnith.technophoto.presentation.response.RegisterResponse;
import com.zinnith.technophoto.presentation.response.TokenResponse;

public interface AuthService {
    TokenResponse login(LoginRequest request);
    RegisterResponse registrar(RegisterRequest request);
}
