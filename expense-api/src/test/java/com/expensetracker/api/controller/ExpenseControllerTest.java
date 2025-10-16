package com.expensetracker.api.controller;

import com.expensetracker.service.dto.ExpenseDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration test for ExpenseController.
 * - Uses MockMvc to simulate HTTP calls.
 * - Disables Spring Security filters (JWT not needed here).
 */

/*
@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private ExpenseDTO expenseDTO;

    @BeforeEach
    void setup() {
        expenseDTO = new ExpenseDTO();
        expenseDTO.setTitle("Laptop");
        expenseDTO.setAmount(1500.0);
        expenseDTO.setDate(LocalDate.now());
    }

    @Test
    void testAddAndGetExpense() throws Exception {
        // 1️⃣ Add expense
        mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(expenseDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.title").value("Laptop"));

        // 2️⃣ Get all expenses
        mockMvc.perform(get("/api/expenses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].title").value("Laptop"));
    }
}

 */
