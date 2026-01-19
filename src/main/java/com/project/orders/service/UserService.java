package com.project.orders.service;

import com.project.orders.model.dto.LoginRequestDTO;
import com.project.orders.model.dto.LoginResponseDTO;
import com.project.orders.model.dto.LogoutResponseDTO;
import com.project.orders.model.entity.User;
import com.project.orders.repository.UserRepository;
import com.project.orders.security.JwtUtil;
import com.project.orders.security.TokenBlacklist;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final TokenBlacklist tokenBlacklist;
    private final JwtUtil jwtUtil;

    public UserService(UserRepository userRepository,
                       BCryptPasswordEncoder passwordEncoder,
                       TokenBlacklist tokenBlacklist,
                       JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenBlacklist = tokenBlacklist;
        this.jwtUtil = jwtUtil;
    }

    public LoginResponseDTO login(LoginRequestDTO request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> {
                    log.warn("Login failed: username not found");
                    return new RuntimeException("Invalid username or password");
                });

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            log.warn("Login failed: invalid credentials");
            throw new RuntimeException("Invalid username or password");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

        log.info("Login successful");

        LoginResponseDTO response = new LoginResponseDTO();
        response.setUsername(user.getUsername());
        response.setRole(user.getRole());
        response.setToken(token);

        return response;
    }



    public LogoutResponseDTO logout(String token) {
        tokenBlacklist.blacklist(token);

        LogoutResponseDTO response = new LogoutResponseDTO();
        response.setMessage("Logged out successfully");
        return response;
    }
}
