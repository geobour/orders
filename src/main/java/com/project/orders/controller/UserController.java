//package com.project.orders.controller;
//
//import com.project.orders.model.dto.LoginRequestDTO;
//import com.project.orders.model.dto.LoginResponseDTO;
//import com.project.orders.service.UserService;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/auth")
//public class UserController {
//
//    private final UserService userService;
//
//    public UserController(UserService userService) {
//        this.userService = userService;
//    }
//
//    @PostMapping("/login")
//    public LoginResponseDTO login(@RequestBody LoginRequestDTO request) {
//        return userService.login(request);
//    }
//
//    @PostMapping("/logout")
//    public String logout(@RequestHeader("Authorization") String authHeader) {
//        String token = authHeader.replace("Bearer ", "");
//        return userService.logout(token);
//    }
//}
//
