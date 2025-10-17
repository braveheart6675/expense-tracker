package com.expensetracker.service.core.api;

import com.expensetracker.service.dto.CategoryDTO;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface CategoryService {
    CategoryDTO addCategory(CategoryDTO dto);

    List<CategoryDTO> getAllCategories();

    CategoryDTO updateCategory(Long id, CategoryDTO dto);

    void deleteCategory(@PathVariable Long id);
}
