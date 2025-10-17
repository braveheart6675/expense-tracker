package com.expensetracker.service.core;


import com.expensetracker.domain.entity.User;
import com.expensetracker.domain.exception.ResourceNotFoundException;
import com.expensetracker.domain.repository.ExpenseRepository;
import com.expensetracker.domain.repository.UserRepository;
import com.expensetracker.service.dto.ExpenseDTO;
import com.expensetracker.service.mapper.ExpenseMapper;
import com.expensetracker.domain.entity.Expense;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    @Override
    public ExpenseDTO addExpense(ExpenseDTO expense, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Expense entity = ExpenseMapper.toEntity(expense);
        entity.setUser(user);
        Expense saved = expenseRepository.save(entity);
        return ExpenseMapper.toDto(saved);
    }

    @Override
    public ExpenseDTO updateExpense(Long id, ExpenseDTO dto) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense with ID " + id + " not found"));

        expense.setTitle(dto.getTitle());
        expense.setAmount(dto.getAmount());
        expense.setDate(dto.getDate());

        Expense updated = expenseRepository.save(expense);
        return ExpenseMapper.toDto(updated);
    }

    @Override
    public List<ExpenseDTO> getAllExpenses(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return expenseRepository.findByUserId(user.getId())
                .stream()
                .map(ExpenseMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ExpenseDTO getExpenseById(Long id) {
        return expenseRepository.findById(id)
                .map(ExpenseMapper::toDto)
                .orElseThrow(() -> new NoSuchElementException("Expense not found with id: " + id));
    }

    @Override
    public void deleteExpense(Long id) {
        if (!expenseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Expense with ID " + id + " not found");
        }
        expenseRepository.deleteById(id);
    }

    public List<Expense> getUserExpenses(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return expenseRepository.findByUserId(user.getId());
    }

    @Override
    public List<ExpenseDTO> getAllExpensesWithFilters(String username, Long categoryId, Double minAmount, Double maxAmount,
                                                      LocalDate startDate, LocalDate endDate) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return expenseRepository.findByFilters(user.getId(), categoryId, minAmount, maxAmount, startDate, endDate)
                .stream()
                .map(ExpenseMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<Expense> getUserExpensesWithFilters(String username, Long categoryId, Double minAmount, Double maxAmount,
                                                    LocalDate startDate, LocalDate endDate) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return expenseRepository.findByFilters(user.getId(), categoryId, minAmount, maxAmount, startDate, endDate);
    }

}