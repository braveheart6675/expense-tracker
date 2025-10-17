package com.expensetracker.service.core.api;

import com.expensetracker.domain.entity.Expense;
import com.expensetracker.service.dto.ExpenseDTO;
import com.expensetracker.service.dto.MonthlyReportDTO;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseService {

    /**
     * Adds a new expense record to the database.
     *
     * @param expense expense data transfer object
     * @return the saved expense as DTO
     */
    ExpenseDTO addExpense(ExpenseDTO expense, String username);

    /**
     * Update expense record to the database.
     *
     * @param id ,     dto expense data transfer object
     * @return the saved expense as DTO
     */
    ExpenseDTO updateExpense(Long id, ExpenseDTO dto);

    /**
     * Returns a list of all expenses in the system.
     *
     * @return list of ExpenseDTO
     */
    List<ExpenseDTO> getAllExpenses(String username);

    /**
     * Retrieves an expense by its ID.
     *
     * @param id unique identifier
     * @return ExpenseDTO if found, otherwise throws exception
     */
    ExpenseDTO getExpenseById(Long id);

    /**
     * Deletes an expense by ID.
     *
     * @param id identifier of the expense to delete
     */
    void deleteExpense(Long id);


    /**
     * Returns a list of all expenses of a user
     *
     * @return list of ExpenseDTO
     */
    List<ExpenseDTO> getUserExpenses(String username);

    /**
     * Returns a list of all expenses of a user
     *
     * @return list of ExpenseDTO
     */
    List<ExpenseDTO> getUserExpensesWithFilters(String username, Long categoryId, Double minAmount, Double maxAmount, LocalDate startDate, LocalDate endDate);

    /**
     * Returns a list of all expenses of a user
     *
     * @return list of ExpenseDTO
     */
    List<ExpenseDTO> getAllExpensesWithFilters(String username, Long categoryId, Double minAmount, Double maxAmount, LocalDate startDate, LocalDate endDate);


    /**
     * Returns a list of all reports
     *
     * @return list of MonthlyReportDTO
     */
    List<MonthlyReportDTO> getMonthlyReport(String username, int year);

}
