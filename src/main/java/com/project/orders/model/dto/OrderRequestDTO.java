package com.project.orders.model.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class OrderRequestDTO {

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Status is required")
    @Pattern(regexp = "NEW|PROCESSING|COMPLETED", message = "Status must be NEW, PROCESSING, or COMPLETED")
    private String status;
}
