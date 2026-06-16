package com.example.orderservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequestDTO {
    @NotNull(message = "Student ID must not be null")
    private Long studentId;

    @NotNull(message = "Course ID must not be null")
    private Long courseId;
}
