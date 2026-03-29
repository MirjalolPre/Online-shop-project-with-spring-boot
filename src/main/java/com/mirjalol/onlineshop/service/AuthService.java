package com.mirjalol.onlineshop.service;

import com.mirjalol.onlineshop.dto.request.LoginRequest;
import com.mirjalol.onlineshop.dto.request.RegisterRequest;
import com.mirjalol.onlineshop.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}