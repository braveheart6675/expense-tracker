package com.expensetracker.service.dto;

import lombok.*;

import java.time.YearMonth;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MonthlyReportDTO {
    private YearMonth month;
    private double totalAmount;
    private long transactionCount;
    private double maxExpense;
    private double minExpense;
    private double averageExpense;
    private Map<String, Double> categoryBreakdown;
}
