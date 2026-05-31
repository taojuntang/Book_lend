package com.example.service.impl;

import com.example.dto.LoginRequest;
import com.example.dto.LoginResponse;
import com.example.dto.RegisterRequest;
import com.example.dto.VerifyUserRequest;
import com.example.dto.ResetPasswordRequest;
import com.example.entity.User;
import com.example.repository.UserRepository;
import com.example.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    
    @Override
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("用户名或密码错误"));
        
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }
        
        String expectedRole = request.getType().equals("admin") ? "1" : "0";
        if (!String.valueOf(user.getRole()).equals(expectedRole)) {
            throw new RuntimeException("用户类型不匹配");
        }
        
        String token = generateToken(user.getId(), user.getUsername());
        
        return new LoginResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole() == 1 ? "admin" : "user",
                token
        );
    }
    
    @Override
    public void register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }
        
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("邮箱已被注册");
        }
        
        User user = new User();
        user.setUsername(request.getUsername());
        user.setName(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(0);
        
        userRepository.save(user);
    }
    
    @Override
    public void verifyUser(VerifyUserRequest request) {
        User user = userRepository.findByUsernameAndEmail(request.getUsername(), request.getEmail())
                .orElseThrow(() -> new RuntimeException("用户名或邮箱不匹配"));
        
        if (user.getRole() != 0) {
            throw new RuntimeException("仅支持用户密码重置");
        }
    }
    
    @Override
    public void resetPassword(ResetPasswordRequest request) {
        User user = userRepository.findByUsernameAndEmail(request.getUsername(), request.getEmail())
                .orElseThrow(() -> new RuntimeException("用户名或邮箱不匹配"));
        
        if (user.getRole() != 0) {
            throw new RuntimeException("仅支持用户密码重置");
        }
        
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }
    
    private String generateToken(Long userId, String username) {
        return java.util.Base64.getEncoder()
                .encodeToString((userId + ":" + username + ":" + System.currentTimeMillis()).getBytes());
    }
}