package com.example.dto;

public class LoginResponse {
    private Long id;
    private String username;
    private String email;
    private String type;
    private String token;
    
    public LoginResponse() {}
    
    public LoginResponse(Long id, String username, String email, String type, String token) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.type = type;
        this.token = token;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
}