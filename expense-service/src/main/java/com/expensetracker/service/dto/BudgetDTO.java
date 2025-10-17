package com.expensetracker.service.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BudgetDTO {
    private Long id;
    private Double limitAmount;
    private LocalDate startDate;
    private LocalDate endDate;
}
