package com.expensetracker.api.controller;

import com.expensetracker.service.core.ExpenseService;
import com.expensetracker.service.dto.ExpenseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService service;

    @PostMapping
    public ResponseEntity<ExpenseDTO> addExpense(@Valid @RequestBody ExpenseDTO dto) {
        ExpenseDTO saved = service.addExpense(dto);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseDTO> updateExpense(
            @PathVariable("id") Long id,
            @Valid @RequestBody ExpenseDTO dto) {
        return ResponseEntity.ok(service.updateExpense(id, dto));
    }

    @GetMapping
    public ResponseEntity<List<ExpenseDTO>> getAll() {
        List<ExpenseDTO> list = service.getAllExpenses();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseDTO> getById(@PathVariable("id") Long id) {
        ExpenseDTO dto = service.getExpenseById(id);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }

}
