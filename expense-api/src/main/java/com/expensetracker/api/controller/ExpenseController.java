package com.expensetracker.api.controller;

import com.expensetracker.api.response.ApiResponse;
import com.expensetracker.service.core.api.ExpenseService;
import com.expensetracker.service.dto.ExpenseDTO;
import com.expensetracker.service.dto.MonthlyReportDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Expense", description = "Manage user expenses and reports")
@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService service;

    @Operation(
            summary = "Get logged-in user's expenses",
            description = "Retrieves expenses for the currently authenticated user",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Expenses retrieved successfully",
                            content = @Content(schema = @Schema(implementation = ExpenseDTO.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "400",
                            description = "Invalid request"
                    )
            }
    )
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

    @Operation(
            summary = "Get user's expenses with optional filters",
            description = "Retrieve a user's expenses filtered by category, amount range, and date range",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Expenses retrieved successfully",
                            content = @Content(schema = @Schema(implementation = ExpenseDTO.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "400",
                            description = "Invalid request"
                    )
            }
    )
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

    @Operation(
            summary = "Filter all user expenses",
            description = "Retrieve all expenses with optional filters applied",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Expenses retrieved successfully",
                            content = @Content(schema = @Schema(implementation = ExpenseDTO.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "400",
                            description = "Invalid request"
                    )
            }
    )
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

    @Operation(
            summary = "Add a new expense",
            description = "Creates a new expense for the authenticated user",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Expense created successfully",
                            content = @Content(schema = @Schema(implementation = ExpenseDTO.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "400",
                            description = "Invalid request"
                    )
            }
    )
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

    @Operation(
            summary = "Get all user expenses",
            description = "Retrieve all expenses for the authenticated user",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Expenses retrieved successfully",
                            content = @Content(schema = @Schema(implementation = ExpenseDTO.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "400",
                            description = "Invalid request"
                    )
            }
    )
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

    @Operation(
            summary = "Get expense by ID",
            description = "Retrieve a specific expense by its ID",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Expense retrieved successfully",
                            content = @Content(schema = @Schema(implementation = ExpenseDTO.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "404",
                            description = "Expense not found"
                    )
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ExpenseDTO>> getExpenseById(@PathVariable("id") Long id) {
        ExpenseDTO dto = service.getExpenseById(id);
        return ResponseEntity.ok(ApiResponse.<ExpenseDTO>builder()
                .status("success")
                .message("Expense retrieved successfully")
                .data(dto)
                .build());
    }

    @Operation(
            summary = "Update an existing expense",
            description = "Updates an existing expense identified by its ID",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Expense updated successfully",
                            content = @Content(schema = @Schema(implementation = ExpenseDTO.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "404",
                            description = "Expense not found"
                    )
            }
    )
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

    @Operation(
            summary = "Delete an expense",
            description = "Deletes an expense identified by its ID",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Expense deleted successfully"
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "404",
                            description = "Expense not found"
                    )
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteExpense(@PathVariable("id") Long id) {
        service.deleteExpense(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .status("success")
                .message("Expense deleted successfully")
                .build());
    }

    @Operation(
            summary = "Generate monthly expense report",
            description = "Generates a monthly expense report for the authenticated user",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Monthly report generated successfully",
                            content = @Content(schema = @Schema(implementation = MonthlyReportDTO.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "400",
                            description = "Invalid request"
                    )
            }
    )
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
