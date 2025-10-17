package com.expensetracker.service.core;

import com.expensetracker.service.dto.CategoryDTO;

import java.util.List;

public interface CategoryService {
    CategoryDTO addCategory(CategoryDTO dto);
    List<CategoryDTO> getAllCategories();
}
