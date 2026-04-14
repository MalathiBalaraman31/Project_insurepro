package com.insurepro_backend.iam.controller;



import com.insurepro_backend.config.JwtUtil;
import com.insurepro_backend.iam.dto.LoginRequestDTO;
import com.insurepro_backend.iam.dto.LoginResponseDTO;
import com.insurepro_backend.iam.dto.UserDTO;
import com.insurepro_backend.iam.dto.UserResponseDTO;
import com.insurepro_backend.iam.entity.User;
import com.insurepro_backend.iam.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "auth-controller", description = "Authentication APIs")
public class AuthController {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository repository, PasswordEncoder encoder, JwtUtil jwtUtil) {
        this.repository = repository;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }
    
 
    @PostMapping("/register")
    public UserResponseDTO register(@Valid @RequestBody UserDTO dto) {

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(encoder.encode(dto.getPassword()));
        user.setRole(dto.getRole().toUpperCase());

        
User saved = repository.save(user);

        return new UserResponseDTO(
                saved.getUserId(),
                saved.getName(),
                saved.getEmail(),
                saved.getRole(),
                saved.getCreatedAt()
        );
    }



    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO dto) {

        User user = repository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!encoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
        return new LoginResponseDTO(token);
    }

    @PostMapping("/logout")
    public String logout() {
        return "Logged out successfully";
    }

    
}
