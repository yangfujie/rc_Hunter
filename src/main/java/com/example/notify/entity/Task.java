package com.example.notify.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Data
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String vendorId;
    @Column(columnDefinition = "TEXT")
    private String payload; // JSON字符串
    private String status; // PENDING, PROCESSING, SUCCESS, FAILED
    private Integer retryCount = 0;
    private Integer maxRetries = 3;
    private LocalDateTime nextRetryTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}