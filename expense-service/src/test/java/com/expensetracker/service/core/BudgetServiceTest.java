package com.expensetracker.service.core;

import com.expensetracker.domain.entity.Budget;
import com.expensetracker.domain.entity.User;
import com.expensetracker.domain.repository.BudgetRepository;
import com.expensetracker.domain.repository.UserRepository;
import com.expensetracker.service.dto.BudgetDTO;
import com.expensetracker.service.mapper.BudgetMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

class BudgetServiceTest {

    @Mock
    private BudgetRepository budgetRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private BudgetServiceImpl budgetService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSetBudget() {
        // Mock user
        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("testuser");
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(mockUser));

        // Prepare DTO
        BudgetDTO dto = BudgetDTO.builder()
                .limitAmount(1000.0)
                .startDate(LocalDate.now())
                .endDate(LocalDate.now().plusMonths(1))
                .build();

        Budget savedBudget = BudgetMapper.toEntity(dto);
        savedBudget.setId(1L);
        savedBudget.setUser(mockUser);
        when(budgetRepository.save(savedBudget)).thenReturn(savedBudget);

        BudgetDTO result = budgetService.setBudget("testuser", dto);

        assertNotNull(result);
        assertEquals(1000.0, result.getLimitAmount());
    }
}
