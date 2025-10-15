package com.expensetracker.service.core;


import com.expensetracker.domain.exception.ResourceNotFoundException;
import com.expensetracker.domain.repository.ExpenseRepository;
import com.expensetracker.service.dto.ExpenseDTO;
import com.expensetracker.service.mapper.ExpenseMapper;
import com.expensetracker.domain.entity.Expense;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {
    private final ExpenseRepository repository;

    @Override
    public ExpenseDTO addExpense(ExpenseDTO expense) {
        Expense entity = ExpenseMapper.toEntity(expense);
        Expense saved = repository.save(entity);
        return ExpenseMapper.toDto(saved);
    }

    @Override
    public ExpenseDTO updateExpense(Long id, ExpenseDTO dto) {
        Expense expense = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense with ID " + id + " not found"));

        expense.setTitle(dto.getTitle());
        expense.setAmount(dto.getAmount());
        expense.setDate(dto.getDate());

        Expense updated = repository.save(expense);
        return ExpenseMapper.toDto(updated);
    }

    @Override
    public List<ExpenseDTO> getAllExpenses() {
        return repository.findAll()
                .stream()
                .map(ExpenseMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ExpenseDTO getExpenseById(Long id) {
        return repository.findById(id)
                .map(ExpenseMapper::toDto)
                .orElseThrow(() -> new NoSuchElementException("Expense not found with id: " + id));
    }

    @Override
    public void deleteExpense(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Expense with ID " + id + " not found");
        }
        repository.deleteById(id);
    }

}