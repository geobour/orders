package com.project.orders.model.dto;

import lombok.Data;

@Data
public class LoginResponseDTO {
    private String username;
    private String role;
    private String token;
}
