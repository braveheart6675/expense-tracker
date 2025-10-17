package com.expensetracker.service.core;


import com.expensetracker.domain.entity.Category;
import com.expensetracker.domain.entity.User;
import com.expensetracker.domain.exception.ResourceNotFoundException;
import com.expensetracker.domain.repository.CategoryRepository;
import com.expensetracker.domain.repository.ExpenseRepository;
import com.expensetracker.domain.repository.UserRepository;
import com.expensetracker.service.core.api.ExpenseService;
import com.expensetracker.service.dto.ExpenseDTO;
import com.expensetracker.service.dto.MonthlyReportDTO;
import com.expensetracker.service.mapper.ExpenseMapper;
import com.expensetracker.domain.entity.Expense;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;


    @Override
    public ExpenseDTO addExpense(ExpenseDTO expense, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Category category = categoryRepository.findById(expense.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Expense entity = ExpenseMapper.toEntity(expense, user, category);
        entity.setUser(user);
        Expense saved = expenseRepository.save(entity);
        return ExpenseMapper.toDTO(saved);
    }

    @Override
    public ExpenseDTO updateExpense(Long id, ExpenseDTO dto) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense with ID " + id + " not found"));

        expense.setTitle(dto.getTitle());
        expense.setAmount(dto.getAmount());
        expense.setDate(dto.getDate());

        Expense updated = expenseRepository.save(expense);
        return ExpenseMapper.toDTO(updated);
    }

    @Override
    public List<ExpenseDTO> getAllExpenses(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return expenseRepository.findByUserId(user.getId())
                .stream()
                .map(ExpenseMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ExpenseDTO getExpenseById(Long id) {
        return expenseRepository.findById(id)
                .map(ExpenseMapper::toDTO)
                .orElseThrow(() -> new NoSuchElementException("Expense not found with id: " + id));
    }

    @Override
    public void deleteExpense(Long id) {
        if (!expenseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Expense with ID " + id + " not found");
        }
        expenseRepository.deleteById(id);
    }

    public List<ExpenseDTO> getUserExpenses(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return expenseRepository.findByUserId(user.getId())
                .stream()
                .map(ExpenseMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseDTO> getAllExpensesWithFilters(String username, Long categoryId, Double minAmount, Double maxAmount,
                                                      LocalDate startDate, LocalDate endDate) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));


        return expenseRepository.findByFilters(user.getId(), categoryId, minAmount, maxAmount, startDate, endDate)
                .stream()
                .map(ExpenseMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseDTO> getUserExpensesWithFilters(String username, Long categoryId, Double minAmount, Double maxAmount,
                                                    LocalDate startDate, LocalDate endDate) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return expenseRepository.findByFilters(user.getId(), categoryId, minAmount, maxAmount, startDate, endDate)
                .stream()
                .map(ExpenseMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<MonthlyReportDTO> getMonthlyReport(String username, int year) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Expense> expenses = expenseRepository.findByUserAndDateBetween(user, LocalDate.of(year, 1, 1), LocalDate.of(year, 12, 31));

        Map<YearMonth, List<Expense>> groupedByMonth = expenses.stream()
                .collect(Collectors.groupingBy(exp -> YearMonth.from(exp.getDate())));

        List<MonthlyReportDTO> reports = new ArrayList<>();

        for (var entry : groupedByMonth.entrySet()) {
            YearMonth month = entry.getKey();
            List<Expense> monthExpenses = entry.getValue();

            double total = monthExpenses.stream().mapToDouble(Expense::getAmount).sum();
            double max = monthExpenses.stream().mapToDouble(Expense::getAmount).max().orElse(0);
            double min = monthExpenses.stream().mapToDouble(Expense::getAmount).min().orElse(0);
            double avg = monthExpenses.stream().mapToDouble(Expense::getAmount).average().orElse(0);

            Map<String, Double> categoryMap = monthExpenses.stream()
                    .filter(e -> e.getCategory() != null)
                    .collect(Collectors.groupingBy(
                            e -> e.getCategory().getName(),
                            Collectors.summingDouble(Expense::getAmount)
                    ));

            reports.add(MonthlyReportDTO.builder()
                    .month(month)
                    .totalAmount(total)
                    .transactionCount(monthExpenses.size())
                    .maxExpense(max)
                    .minExpense(min)
                    .averageExpense(avg)
                    .categoryBreakdown(categoryMap)
                    .build());
        }

        reports.sort(Comparator.comparing(MonthlyReportDTO::getMonth));

        return reports;
    }


}