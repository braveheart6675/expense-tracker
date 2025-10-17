package com.expensetracker.api.controller;

import com.expensetracker.api.response.ApiResponse;
import com.expensetracker.domain.entity.Expense;
import com.expensetracker.service.core.api.ExpenseService;
import com.expensetracker.service.dto.ExpenseDTO;
import com.expensetracker.service.dto.MonthlyReportDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Expense")
@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService service;

    @GetMapping("/user/me")
    public ResponseEntity<ApiResponse<List<ExpenseDTO>>> getUserExpenses() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        List<ExpenseDTO> expenses = service.getUserExpenses(username);

        return ResponseEntity.ok(ApiResponse.<List<ExpenseDTO>>builder()
                .status("success")
                .message("Expenses retrieved successfully")
                .data(expenses)
                .build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<ExpenseDTO>>> getUserExpenses(
            @PathVariable("userId") Long userId,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Double minAmount,
            @RequestParam(required = false) Double maxAmount,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        List<ExpenseDTO> expenses = service.getUserExpensesWithFilters(username, categoryId, minAmount, maxAmount, startDate, endDate);

        return ResponseEntity.ok(ApiResponse.<List<ExpenseDTO>>builder()
                .status("success")
                .message("Expenses retrieved successfully")
                .data(expenses)
                .build());
    }

    @GetMapping("/filter")
    public ResponseEntity<ApiResponse<List<ExpenseDTO>>> getAllExpenses(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Double minAmount,
            @RequestParam(required = false) Double maxAmount,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        List<ExpenseDTO> list = service.getAllExpensesWithFilters(username, categoryId, minAmount, maxAmount, startDate, endDate);
        return ResponseEntity.ok(ApiResponse.<List<ExpenseDTO>>builder()
                .status("success")
                .message("Expenses retrieved successfully")
                .data(list)
                .build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ExpenseDTO>> addExpense(@RequestBody ExpenseDTO dto) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        ExpenseDTO saved = service.addExpense(dto, username);
        return ResponseEntity.ok(ApiResponse.<ExpenseDTO>builder()
                .status("success")
                .message("Expense created successfully")
                .data(saved)
                .build());
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<ExpenseDTO>>> getAllExpenses() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        List<ExpenseDTO> list = service.getAllExpenses(username);
        return ResponseEntity.ok(ApiResponse.<List<ExpenseDTO>>builder()
                .status("success")
                .message("Expenses retrieved successfully")
                .data(list)
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ExpenseDTO>> getExpenseById(@PathVariable("id") Long id) {
        ExpenseDTO dto = service.getExpenseById(id);
        return ResponseEntity.ok(ApiResponse.<ExpenseDTO>builder()
                .status("success")
                .message("Expense retrieved successfully")
                .data(dto)
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ExpenseDTO>> updateExpense(
            @PathVariable("id") Long id, @RequestBody ExpenseDTO dto) {
        ExpenseDTO updated = service.updateExpense(id, dto);
        return ResponseEntity.ok(ApiResponse.<ExpenseDTO>builder()
                .status("success")
                .message("Expense updated successfully")
                .data(updated)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteExpense(@PathVariable("id") Long id) {
        service.deleteExpense(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .status("success")
                .message("Expense deleted successfully")
                .build());
    }

    @GetMapping("/report/monthly")
    public ResponseEntity<ApiResponse<List<MonthlyReportDTO>>> getMonthlyReport(@RequestParam("year") int year) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        List<MonthlyReportDTO> report = service.getMonthlyReport(username, year);

        return ResponseEntity.ok(ApiResponse.<List<MonthlyReportDTO>>builder()
                .status("success")
                .message("Monthly report generated successfully")
                .data(report)
                .build());
    }
}
