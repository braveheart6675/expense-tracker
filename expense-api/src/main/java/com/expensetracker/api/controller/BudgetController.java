package com.expensetracker.api.controller;

import com.expensetracker.service.core.api.BudgetService;
import com.expensetracker.service.dto.BudgetDTO;
import com.expensetracker.api.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Budget", description = "User budget management")
@RestController
@RequestMapping("/api/budget")
@RequiredArgsConstructor
public class BudgetController {

    private final BudgetService service;

    @PostMapping
    @Operation(
            summary = "Set user budget",
            description = "Sets the budget for the authenticated user",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Budget set successfully",
                            content = @Content(schema = @Schema(implementation = BudgetDTO.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "400",
                            description = "Invalid request"
                    )
            }
    )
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
    @Operation(
            summary = "Check if budget is exceeded",
            description = "Checks whether the authenticated user has exceeded their budget",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Budget status retrieved",
                            content = @Content(schema = @Schema(implementation = Boolean.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "400",
                            description = "Invalid request"
                    )
            }
    )
    public ResponseEntity<ApiResponse<Boolean>> checkBudgetExceeded() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        boolean exceeded = service.isBudgetExceeded(username);

        return ResponseEntity.ok(ApiResponse.<Boolean>builder()
                .status("success")
                .message(exceeded ? "Budget exceeded" : "Within budget")
                .data(exceeded)
                .build());
    }
}
