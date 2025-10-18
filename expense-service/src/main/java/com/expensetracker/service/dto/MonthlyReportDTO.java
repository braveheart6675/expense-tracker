package com.expensetracker.service.dto;

import lombok.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MonthlyReportDTO {
    private LocalDate month;
    private double totalAmount;
    private long transactionCount;
    private double maxExpense;
    private double minExpense;
    private double averageExpense;
    private Map<String, Double> categoryBreakdown;
}
