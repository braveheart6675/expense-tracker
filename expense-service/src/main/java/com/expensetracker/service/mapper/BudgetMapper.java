package com.expensetracker.service.mapper;

import com.expensetracker.domain.entity.Budget;
import com.expensetracker.service.dto.BudgetDTO;

public class BudgetMapper {

    public static Budget toEntity(BudgetDTO dto) {
        if (dto == null) return null;

        Budget budget = new Budget();
        if (dto.getId() != null && dto.getId() != 0)
            budget.setId(dto.getId());
        budget.setLimitAmount(dto.getLimitAmount());
        budget.setStartDate(dto.getStartDate());
        budget.setEndDate(dto.getEndDate());
        return budget;
    }

    public static BudgetDTO toDTO(Budget budget) {
        if (budget == null) return null;

        return BudgetDTO.builder()
                .id(budget.getId())
                .limitAmount(budget.getLimitAmount())
                .startDate(budget.getStartDate())
                .endDate(budget.getEndDate())
                .build();
    }
}
