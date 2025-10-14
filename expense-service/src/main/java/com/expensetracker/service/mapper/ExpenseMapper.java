package com.expensetracker.service.mapper;

import com.expensetracker.domain.entity.Expense;
import com.expensetracker.service.dto.ExpenseDTO;

public class ExpenseMapper {

    public static ExpenseDTO toDto(Expense entity) {
        if (entity == null) return null;
        ExpenseDTO dto = new ExpenseDTO();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setAmount(entity.getAmount());
        dto.setDate(entity.getDate());
        return dto;
    }

    public static Expense toEntity(ExpenseDTO dto) {
        if (dto == null) return null;
        Expense entity = new Expense();
        entity.setId(dto.getId());
        entity.setTitle(dto.getTitle());
        entity.setAmount(dto.getAmount());
        entity.setDate(dto.getDate());
        return entity;
    }
}
