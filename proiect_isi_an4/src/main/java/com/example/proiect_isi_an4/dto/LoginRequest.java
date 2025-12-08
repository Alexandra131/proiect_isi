package com.example.proiect_isi_an4.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequest {
    
    @NotBlank(message = "Email-ul este obligatoriu")
    @Email(message = "Formatul email-ului nu este valid")
    private String email;
    
    @NotBlank(message = "Parola este obligatorie")
    private String password;

    public LoginRequest() {}
    
    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}

