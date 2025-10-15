package com.expensetracker.service.core;

import com.expensetracker.service.dto.ExpenseDTO;
import java.util.List;

public interface ExpenseService {

    /**
     * Adds a new expense record to the database.
     * @param expense expense data transfer object
     * @return the saved expense as DTO
     */
    ExpenseDTO addExpense(ExpenseDTO expense);

    /**
     * Update expense record to the database.
     * @param  id ,     dto expense data transfer object
     * @return the saved expense as DTO
     */
    ExpenseDTO updateExpense(Long id, ExpenseDTO dto);

    /**
     * Returns a list of all expenses in the system.
     * @return list of ExpenseDTO
     */
    List<ExpenseDTO> getAllExpenses();

    /**
     * Retrieves an expense by its ID.
     * @param id unique identifier
     * @return ExpenseDTO if found, otherwise throws exception
     */
    ExpenseDTO getExpenseById(Long id);

    /**
     * Deletes an expense by ID.
     * @param id identifier of the expense to delete
     */
    void deleteExpense(Long id);
}
