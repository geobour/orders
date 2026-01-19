package com.project.orders.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders", indexes = @Index(name = "idx_created_at", columnList = "createdAt"))
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    private String status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

}
