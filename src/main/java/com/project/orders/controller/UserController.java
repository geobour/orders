package com.project.orders.controller;

import com.project.orders.model.dto.LoginRequestDTO;
import com.project.orders.model.dto.LoginResponseDTO;
import com.project.orders.model.dto.LogoutResponseDTO;
import com.project.orders.model.dto.ResponseEntityDTO;
import com.project.orders.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseEntityDTO<LoginResponseDTO>> login(
            @Valid @RequestBody LoginRequestDTO request,
            HttpServletRequest httpServletRequest) {

        log.info("[{}] Login attempt ", httpServletRequest.getServletPath());

        LoginResponseDTO loginResponse = userService.login(request);

        log.info("[{}] Login successful", httpServletRequest.getServletPath());

        return ResponseEntity.ok(new ResponseEntityDTO<>(200, "Login successful", loginResponse));
    }

    @PostMapping("/logout")
    public ResponseEntity<ResponseEntityDTO<LogoutResponseDTO>> logout(
            @RequestHeader("Authorization") String authHeader,
            HttpServletRequest httpServletRequest) {

        log.info("[{}] Logout attempt", httpServletRequest.getServletPath());

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            log.warn("[{}] Missing or invalid Authorization header", httpServletRequest.getServletPath());
            return ResponseEntity.badRequest()
                    .body(new ResponseEntityDTO<>(400, "Missing or invalid Authorization header", null));
        }

        String token = authHeader.substring(7);
        LogoutResponseDTO logoutResponse = userService.logout(token);

        log.info("[{}] Logout successful", httpServletRequest.getServletPath());
        return ResponseEntity.ok(new ResponseEntityDTO<>(200, "Logout successful", logoutResponse));
    }
}
