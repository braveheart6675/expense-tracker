package com.expensetracker.service.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ExpenseDTO {
    private Long id;
    private String title;
    private double amount;
    private LocalDate date;
}
