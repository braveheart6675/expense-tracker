package com.expensetracker.api.controller;

import com.expensetracker.api.security.JwtAuthenticationFilter;
import com.expensetracker.api.security.JwtTokenProvider;
import com.expensetracker.service.core.api.ExpenseService;
import com.expensetracker.service.dto.ExpenseDTO;
import com.expensetracker.service.dto.MonthlyReportDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ExpenseService service;

    @MockBean
    private JwtTokenProvider jwtTokenProvider;

    @MockBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @BeforeEach
    void setupSecurityContext() {
        SecurityContext securityContext = mock(SecurityContext.class);
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testuser");
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
    }

    @Test
    void testGetUserExpenses_me() throws Exception {
        ExpenseDTO dto1 = createExpenseDTO(1L, "Lunch", 15.0, 1L);
        ExpenseDTO dto2 = createExpenseDTO(2L, "Taxi", 30.0, 2L);
        when(service.getUserExpenses("testuser")).thenReturn(Arrays.asList(dto1, dto2));

        mockMvc.perform(get("/api/expenses/user/me"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.data.length()").value(2))
                .andExpect(jsonPath("$.data[0].title").value("Lunch"))
                .andExpect(jsonPath("$.data[1].title").value("Taxi"));
    }

    @Test
    void testGetUserExpenses_withFilters() throws Exception {
        ExpenseDTO dto = createExpenseDTO(1L, "Dinner", 20.0, 1L);
        when(service.getUserExpensesWithFilters(eq("testuser"), eq(1L), eq(10.0), eq(50.0),
                any(), any())).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/expenses/user/1")
                        .param("categoryId", "1")
                        .param("minAmount", "10")
                        .param("maxAmount", "50"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].title").value("Dinner"));
    }

    @Test
    void testGetAllExpenses_filter() throws Exception {
        ExpenseDTO dto = createExpenseDTO(1L, "Coffee", 5.0, 1L);
        when(service.getAllExpensesWithFilters(eq("testuser"), isNull(), isNull(), isNull(), isNull(), isNull()))
                .thenReturn(List.of(dto));

        mockMvc.perform(get("/api/expenses/filter"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].title").value("Coffee"));
    }

    @Test
    void testAddExpense() throws Exception {
        ExpenseDTO dto = createExpenseDTO(null, "Coffee", 5.0, 1L);
        ExpenseDTO saved = createExpenseDTO(1L, "Coffee", 5.0, 1L);

        when(service.addExpense(any(ExpenseDTO.class), eq("testuser"))).thenReturn(saved);

        mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.title").value("Coffee"));
    }

    @Test
    void testGetAllExpenses_noFilter() throws Exception {
        ExpenseDTO dto = createExpenseDTO(1L, "Lunch", 15.0, 1L);
        when(service.getAllExpenses("testuser")).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/expenses/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].title").value("Lunch"));
    }

    @Test
    void testGetExpenseById() throws Exception {
        ExpenseDTO dto = createExpenseDTO(1L, "Dinner", 20.0, 1L);
        when(service.getExpenseById(1L)).thenReturn(dto);

        mockMvc.perform(get("/api/expenses/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.title").value("Dinner"));
    }

    @Test
    void testUpdateExpense() throws Exception {
        ExpenseDTO dto = createExpenseDTO(null, "Updated Lunch", 18.0, 1L);
        ExpenseDTO updated = createExpenseDTO(1L, "Updated Lunch", 18.0, 1L);
        when(service.updateExpense(eq(1L), any(ExpenseDTO.class))).thenReturn(updated);

        mockMvc.perform(put("/api/expenses/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.title").value("Updated Lunch"));
    }

    @Test
    void testDeleteExpense() throws Exception {
        doNothing().when(service).deleteExpense(1L);

        mockMvc.perform(delete("/api/expenses/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"));
    }

    @Test
    void testGetMonthlyReport() throws Exception {
        MonthlyReportDTO report = new MonthlyReportDTO();
        report.setTotalAmount(100.0);
        when(service.getMonthlyReport("testuser", 2025)).thenReturn(List.of(report));

        mockMvc.perform(get("/api/expenses/report/monthly")
                        .param("year", "2025"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].totalAmount").value(100.0));
    }


    private ExpenseDTO createExpenseDTO(Long id, String title, double amount, Long categoryId) {
        ExpenseDTO dto = new ExpenseDTO();
        dto.setId(id);
        dto.setTitle(title);
        dto.setAmount(amount);
        dto.setDate(LocalDate.now());
        dto.setCategoryId(categoryId);
        return dto;
    }
}
