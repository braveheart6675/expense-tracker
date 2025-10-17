package com.expensetracker.service.core;

import com.expensetracker.domain.entity.Budget;
import com.expensetracker.domain.entity.User;
import com.expensetracker.domain.repository.BudgetRepository;
import com.expensetracker.domain.repository.ExpenseRepository;
import com.expensetracker.domain.repository.UserRepository;
import com.expensetracker.service.core.api.BudgetService;
import com.expensetracker.service.dto.BudgetDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class BudgetServiceImpl implements BudgetService {

    private final BudgetRepository budgetRepository;
    private final UserRepository userRepository;
    private final ExpenseRepository expenseRepository;

    @Override
    public BudgetDTO setBudget(String username, BudgetDTO dto) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Budget budget = Budget.builder()
                .limitAmount(dto.getLimitAmount())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .user(user)
                .build();

        budgetRepository.save(budget);
        dto.setId(budget.getId());
        return dto;
    }

    @Override
    public boolean isBudgetExceeded(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LocalDate now = LocalDate.now();
        Budget budget = budgetRepository.findByUserAndStartDateLessThanEqualAndEndDateGreaterThanEqual(user, now, now)
                .orElse(null);

        if (budget == null) return false;

        Double totalExpenses = expenseRepository.sumByUserAndDateBetween(
                user, budget.getStartDate(), budget.getEndDate());

        return totalExpenses != null && totalExpenses > budget.getLimitAmount();
    }
}
