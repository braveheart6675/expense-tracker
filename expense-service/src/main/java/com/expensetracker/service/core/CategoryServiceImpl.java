package com.expensetracker.service.core;

import com.expensetracker.domain.entity.Category;
import com.expensetracker.domain.entity.Expense;
import com.expensetracker.domain.exception.ResourceNotFoundException;
import com.expensetracker.domain.repository.CategoryRepository;
import com.expensetracker.service.dto.CategoryDTO;
import com.expensetracker.service.mapper.CategoryMapper;
import com.expensetracker.service.mapper.ExpenseMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;

    public CategoryServiceImpl(CategoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public CategoryDTO addCategory(CategoryDTO dto) {
        Category category = new Category();
        category.setName(dto.getName());
        repository.save(category);
        dto.setId(category.getId());
        return dto;
    }

    @Override
    public List<CategoryDTO> getAllCategories() {
        return repository.findAll()
                .stream()
                .map(c -> new CategoryDTO(c.getId(), c.getName()))
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDTO updateCategory(Long id, CategoryDTO dto) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category with ID " + id + " not found"));

        category.setName(dto.getName());

        Category updated = repository.save(category);
        return CategoryMapper.toDto(updated);
    }

    @Override
    public void deleteCategory(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Category with ID " + id + " not found");
        }
        repository.deleteById(id);
    }
}
