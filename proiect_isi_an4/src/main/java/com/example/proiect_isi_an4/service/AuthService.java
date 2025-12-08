package com.example.proiect_isi_an4.service;

import com.example.proiect_isi_an4.dto.AuthResponse;
import com.example.proiect_isi_an4.dto.LoginRequest;
import com.example.proiect_isi_an4.dto.RegisterRequest;
import com.example.proiect_isi_an4.model.User;
import com.example.proiect_isi_an4.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    public AuthResponse register(RegisterRequest request) {
        try {
            if (userRepository.existsByEmail(request.getEmail())) {
                return AuthResponse.error("Un cont cu acest email există deja!");
            }

            if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
                return AuthResponse.error("Un cont cu acest număr de telefon există deja!");
            }

            User user = new User(
                request.getFirstName(),
                request.getLastName(),
                request.getPhoneNumber(),
                request.getEmail(),
                passwordEncoder.encode(request.getPassword())
            );
            
            User savedUser = userRepository.save(user);

            String token = UUID.randomUUID().toString();

            AuthResponse.UserInfo userInfo = new AuthResponse.UserInfo(
                savedUser.getId(),
                savedUser.getFirstName(),
                savedUser.getLastName(),
                savedUser.getEmail(),
                savedUser.getPhoneNumber()
            );
            
            return AuthResponse.success("Cont creat cu succes!", token, userInfo);
            
        } catch (Exception e) {
            return AuthResponse.error("Eroare la crearea contului: " + e.getMessage());
        }
    }
    
    public AuthResponse login(LoginRequest request) {
        try {
            User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);
            
            if (user == null) {
                return AuthResponse.error("Email-ul sau parola sunt incorecte!");
            }

            if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                return AuthResponse.error("Email-ul sau parola sunt incorecte!");
            }

            String token = UUID.randomUUID().toString();

            AuthResponse.UserInfo userInfo = new AuthResponse.UserInfo(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhoneNumber()
            );
            
            return AuthResponse.success("Autentificare reușită!", token, userInfo);
            
        } catch (Exception e) {
            return AuthResponse.error("Eroare la autentificare: " + e.getMessage());
        }
    }
}

