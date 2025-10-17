package com.expensetracker.service.core;

import com.expensetracker.domain.entity.Category;
import com.expensetracker.domain.entity.Expense;
import com.expensetracker.domain.entity.User;
import com.expensetracker.domain.repository.ExpenseRepository;
import com.expensetracker.domain.repository.UserRepository;
import com.expensetracker.service.dto.ExpenseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ExpenseServiceImplTest {

    private ExpenseRepository expenseRepository;
    private UserRepository userRepository;
    private ExpenseServiceImpl service;

    @BeforeEach
    void setup() {
        expenseRepository = Mockito.mock(ExpenseRepository.class);
        userRepository = Mockito.mock(UserRepository.class);
        service = new ExpenseServiceImpl(expenseRepository, userRepository);
    }

    @Test
    void addExpense_shouldReturnSavedDTO() {
        User user = new User();
        user.setId(10L);
        user.setUsername("arman");

        when(userRepository.findByUsername("arman")).thenReturn(Optional.of(user));

        Expense saved = new Expense();
        saved.setId(1L);
        saved.setTitle("Book");
        saved.setAmount(12.5);
        saved.setDate(LocalDate.now());
        saved.setUser(user);

        when(expenseRepository.save(any(Expense.class))).thenReturn(saved);

        ExpenseDTO dto = new ExpenseDTO();
        dto.setTitle("Book");
        dto.setAmount(12.5);

        ExpenseDTO result = service.addExpense(dto, "arman");

        assertEquals(1L, result.getId());
        assertEquals("Book", result.getTitle());
        verify(expenseRepository, times(1)).save(any(Expense.class));
    }

    @Test
    void getAllExpenses_shouldReturnList() {
        User user = new User();
        user.setId(10L);
        user.setUsername("arman");

        Category category = new Category();
        category.setId(1L);
        category.setName("Book");

        when(userRepository.findByUsername("arman")).thenReturn(Optional.of(user));

        when(expenseRepository.findByUserId(10L)).thenReturn(List.of(
                new Expense(1L, "Coffee", 5.0, LocalDate.now(), user, category),
                new Expense(2L, "Lunch", 10.0, LocalDate.now(), user, category)
        ));

        List<ExpenseDTO> list = service.getAllExpenses("arman");
        assertEquals(2, list.size());
        verify(expenseRepository, times(1)).findByUserId(10L);
    }

    @Test
    void getExpenseById_shouldReturnExpense() {
        User user = new User();
        user.setId(5L);
        user.setUsername("arman");

        Category category = new Category();
        category.setId(1L);
        category.setName("Book");

        Expense exp = new Expense(1L, "Pen", 2.5, LocalDate.now(), user, category);
        when(expenseRepository.findById(1L)).thenReturn(Optional.of(exp));

        ExpenseDTO dto = service.getExpenseById(1L);
        assertEquals("Pen", dto.getTitle());
    }

    @Test
    void deleteExpense_shouldCallRepositoryDelete() {
        when(expenseRepository.existsById(1L)).thenReturn(true);

        service.deleteExpense(1L);

        verify(expenseRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteExpense_shouldThrowIfNotExists() {
        when(expenseRepository.existsById(1L)).thenReturn(false);

        assertThrows(RuntimeException.class, () -> service.deleteExpense(1L));
    }
}
