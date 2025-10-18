package com.expensetracker.api.controller;

import com.expensetracker.service.core.api.CategoryService;
import com.expensetracker.service.dto.CategoryDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Category",
        description = "Endpoints for managing expense categories (view, add, update, delete)"
)
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @Operation(
            summary = "Get all categories",
            description = "Retrieves the list of all available categories (e.g. Food, Transport, Rent).",
            responses = {
                    @ApiResponse(responseCode = "200", description = "List of categories retrieved successfully",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = CategoryDTO.class)))
            }
    )
    @GetMapping
    public List<CategoryDTO> getAll() {
        return categoryService.getAllCategories();
    }

    @Operation(
            summary = "Add a new category",
            description = "Creates a new expense category. Example: 'Health', 'Groceries'.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Category created successfully",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = CategoryDTO.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid category data", content = @Content)
            }
    )
    @PostMapping
    public CategoryDTO addCategory(
            @Parameter(description = "Category data to create", required = true)
            @RequestBody CategoryDTO dto
    ) {
        return categoryService.addCategory(dto);
    }

    @Operation(
            summary = "Update a category",
            description = "Updates the details of an existing category by its ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Category updated successfully",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = CategoryDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Category not found", content = @Content)
            }
    )
    @PutMapping("/{id}")
    public CategoryDTO updateCategory(
            @Parameter(description = "ID of the category to update", required = true)
            @PathVariable Long id,
            @Parameter(description = "Updated category data", required = true)
            @RequestBody CategoryDTO dto
    ) {
        return categoryService.updateCategory(id, dto);
    }

    @Operation(
            summary = "Delete a category",
            description = "Deletes an existing category by its ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Category deleted successfully"),
                    @ApiResponse(responseCode = "404", description = "Category not found", content = @Content)
            }
    )
    @DeleteMapping("/{id}")
    public void deleteCategory(
            @Parameter(description = "ID of the category to delete", required = true)
            @PathVariable Long id
    ) {
        categoryService.deleteCategory(id);
    }
}
