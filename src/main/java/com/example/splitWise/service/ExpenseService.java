package com.example.splitWise.service;

import com.example.splitWise.model.Expense;

import java.util.List;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
public interface ExpenseService {
    public Expense createExpense(Expense expense);
    public List<Expense> getAllExpenses();
    public Expense getExpenseById(int id);
}
