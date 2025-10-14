package com.expensetracker.service.core;

import com.expensetracker.domain.repository.ExpenseRepository;
import com.expensetracker.service.dto.ExpenseDTO;
import com.expensetracker.domain.entity.Expense;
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

    private ExpenseRepository repository;
    private ExpenseServiceImpl service;

    @BeforeEach
    void setup() {
        repository = Mockito.mock(ExpenseRepository.class);
        service = new ExpenseServiceImpl(repository);
    }

    @Test
    void addExpense_shouldReturnSavedDTO() {
        Expense exp = new Expense(null, "Book", 12.5, LocalDate.now());
        Expense saved = new Expense(1L, "Book", 12.5, LocalDate.now());

        when(repository.save(any(Expense.class))).thenReturn(saved);

        ExpenseDTO dto = new ExpenseDTO();
        dto.setTitle("Book");
        dto.setAmount(12.5);

        ExpenseDTO result = service.addExpense(dto);

        assertEquals(1L, result.getId());
        assertEquals("Book", result.getTitle());
        verify(repository, times(1)).save(any(Expense.class));
    }

    @Test
    void getAllExpenses_shouldReturnList() {
        when(repository.findAll()).thenReturn(List.of(
                new Expense(1L, "Coffee", 5.0, LocalDate.now()),
                new Expense(2L, "Lunch", 10.0, LocalDate.now())
        ));

        List<ExpenseDTO> list = service.getAllExpenses();
        assertEquals(2, list.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void getExpenseById_shouldReturnExpense() {
        Expense exp = new Expense(1L, "Pen", 2.5, LocalDate.now());
        when(repository.findById(1L)).thenReturn(Optional.of(exp));

        ExpenseDTO dto = service.getExpenseById(1L);
        assertEquals("Pen", dto.getTitle());
    }

    @Test
    void deleteExpense_shouldCallRepositoryDelete() {
        when(repository.existsById(1L)).thenReturn(true);

        service.deleteExpense(1L);

        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void deleteExpense_shouldThrowIfNotExists() {
        when(repository.existsById(1L)).thenReturn(false);

        assertThrows(Exception.class, () -> service.deleteExpense(1L));
    }
}
