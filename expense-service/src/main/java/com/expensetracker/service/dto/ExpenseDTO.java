package com.expensetracker.service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NonNull;

import java.time.LocalDate;

@Data
public class ExpenseDTO {
    private Long id;
    @NotBlank
    private String title;
    @Positive
    private double amount;
    @NotNull
    private LocalDate date;
    @NotNull(message = "Category is required")
    private Long categoryId;
}
