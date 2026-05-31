package com.example.service;

import com.example.dto.LoginRequest;
import com.example.dto.LoginResponse;
import com.example.dto.RegisterRequest;
import com.example.dto.VerifyUserRequest;
import com.example.dto.ResetPasswordRequest;

public interface AuthService {
    LoginResponse login(LoginRequest request);
    void register(RegisterRequest request);
    void verifyUser(VerifyUserRequest request);
    void resetPassword(ResetPasswordRequest request);
}