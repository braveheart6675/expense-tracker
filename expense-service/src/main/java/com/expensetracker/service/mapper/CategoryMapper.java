package com.expensetracker.service.mapper;

import com.expensetracker.domain.entity.Category;
import com.expensetracker.domain.entity.Expense;
import com.expensetracker.service.dto.CategoryDTO;
import com.expensetracker.service.dto.ExpenseDTO;

public class CategoryMapper {
    public static CategoryDTO toDto(Category entity) {
        if (entity == null) return null;
        CategoryDTO dto = new CategoryDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        return dto;
    }
}
