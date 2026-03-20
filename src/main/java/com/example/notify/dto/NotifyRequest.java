package com.example.notify.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class NotifyRequest {
    @NotBlank
    private String target;
    @NotNull
    private Object payload; // 接收任意JSON
}