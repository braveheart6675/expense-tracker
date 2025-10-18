package com.expensetracker.service.mapper;

import com.expensetracker.domain.entity.Category;
import com.expensetracker.domain.entity.Expense;
import com.expensetracker.domain.entity.User;
import com.expensetracker.service.dto.ExpenseDTO;

public class ExpenseMapper {

    public static ExpenseDTO toDTO(Expense expense) {
        ExpenseDTO dto = new ExpenseDTO();
        dto.setId(expense.getId());
        dto.setTitle(expense.getTitle());
        dto.setAmount(expense.getAmount());
        dto.setDate(expense.getDate());
        dto.setCategoryId(expense.getCategory().getId());
        return dto;
    }


    public static Expense toEntity(ExpenseDTO dto, User user, Category category) {
        Expense expense = new Expense();
        if (dto.getId() != null && dto.getId() != 0)
            expense.setId(dto.getId());
        expense.setTitle(dto.getTitle());
        expense.setAmount(dto.getAmount());
        expense.setDate(dto.getDate());
        expense.setUser(user);
        expense.setCategory(category);
        return expense;
    }

}
