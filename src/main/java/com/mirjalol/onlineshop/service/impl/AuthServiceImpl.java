package com.mirjalol.onlineshop.service.impl;

import com.mirjalol.onlineshop.dto.request.LoginRequest;
import com.mirjalol.onlineshop.dto.request.RegisterRequest;
import com.mirjalol.onlineshop.dto.response.AuthResponse;
import com.mirjalol.onlineshop.entity.Role;
import com.mirjalol.onlineshop.entity.User;
import com.mirjalol.onlineshop.exception.ResourceNotFoundException;
import com.mirjalol.onlineshop.mapper.UserMapper;
import com.mirjalol.onlineshop.repository.UserRepository;
import com.mirjalol.onlineshop.security.JwtService;
import com.mirjalol.onlineshop.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.ROLE_USER);

        userRepository.save(user);

        String token = jwtService.generateToken(user.getEmail());
        AuthResponse response = userMapper.toAuthResponse(user);
        response.setToken(token);
        return response;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid password");
        }

        String token = jwtService.generateToken(user.getEmail());
        AuthResponse response = userMapper.toAuthResponse(user);
        response.setToken(token);
        return response;
    }
}