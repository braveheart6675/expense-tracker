package com.expensetracker.service.core.api;

import com.expensetracker.service.dto.BudgetDTO;

public interface BudgetService {
    BudgetDTO setBudget(String username, BudgetDTO dto);

    boolean isBudgetExceeded(String username);

}
