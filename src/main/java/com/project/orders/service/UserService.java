//package com.project.orders.service;
//
//import com.project.orders.model.dto.LoginRequestDTO;
//import com.project.orders.model.dto.LoginResponseDTO;
//import com.project.orders.model.entity.BlacklistedToken;
//import com.project.orders.model.entity.User;
//import com.project.orders.repository.BlacklistedTokenRepository;
//import com.project.orders.repository.UserRepository;
//import com.project.orders.security.JwtUtil;
//import org.modelmapper.ModelMapper;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//
//@Service
//public class UserService {
//
//    private final UserRepository userRepository;
//    private final BlacklistedTokenRepository blacklistRepo;
//    private final PasswordEncoder passwordEncoder;
//    private final JwtUtil jwtUtil;
//    private final ModelMapper mapper;
//
//    public UserService(UserRepository userRepository, BlacklistedTokenRepository blacklistRepo,
//                       PasswordEncoder passwordEncoder, JwtUtil jwtUtil, ModelMapper mapper) {
//        this.userRepository = userRepository;
//        this.blacklistRepo = blacklistRepo;
//        this.passwordEncoder = passwordEncoder;
//        this.jwtUtil = jwtUtil;
//        this.mapper = mapper;
//    }
//
//    public User register(User user) {
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        return userRepository.save(user);
//    }
//
//    public LoginResponseDTO login(LoginRequestDTO dto) {
//        User user = userRepository.findByUsername(dto.getUsername())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
//            throw new RuntimeException("Invalid credentials");
//        }
//
//        LoginResponseDTO resp = mapper.map(user, LoginResponseDTO.class);
//        resp.setToken(jwtUtil.generateToken(user.getUsername()));
//        return resp;
//    }
//
//    public String logout(String token) {
//        BlacklistedToken blacklisted = new BlacklistedToken();
//        blacklisted.setToken(token);
//        blacklisted.setBlacklistedAt(LocalDateTime.now());
//        blacklistRepo.save(blacklisted);
//        return "Token blacklisted successfully";
//    }
//}
