package com.expensetracker.api.controller;

import com.expensetracker.service.core.api.BudgetService;
import com.expensetracker.service.dto.BudgetDTO;
import com.expensetracker.api.response.ApiResponse;
import com.expensetracker.service.dto.MonthlyReportDTO;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Budget")
@RestController
@RequestMapping("/api/budget")
@RequiredArgsConstructor
public class BudgetController {

    private final BudgetService service;

    @PostMapping
    public ResponseEntity<ApiResponse<BudgetDTO>> setBudget(@RequestBody BudgetDTO dto) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        BudgetDTO saved = service.setBudget(username, dto);

        return ResponseEntity.ok(ApiResponse.<BudgetDTO>builder()
                .status("success")
                .message("Budget set successfully")
                .data(saved)
                .build());
    }

    @GetMapping("/exceeded")
    public ResponseEntity<ApiResponse<Boolean>> checkBudgetExceeded() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        boolean exceeded = service.isBudgetExceeded(username);

        return ResponseEntity.ok(ApiResponse.<Boolean>builder()
                .status("success")
                .message("Budget exceeded!\" : \"Within budget")
                .data(exceeded)
                .build());
    }
}
