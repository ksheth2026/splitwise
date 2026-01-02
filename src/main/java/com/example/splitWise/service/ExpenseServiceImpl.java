package com.example.splitWise.service;

import com.example.splitWise.model.Expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
@Service
public class ExpenseServiceImpl implements ExpenseService {
    private Map<String, Expense> idVsExpense = new HashMap<>();
    private final GroupService groupService;

    public ExpenseServiceImpl(GroupService groupService) {
        this.groupService = groupService;
    }

    @Override
    public Expense createExpense(Expense expense) {
        idVsExpense.put(expense.getId(), expense);
        groupService.addExpense(expense.getGroupId(), expense);
        return expense;
    }

    @Override
    public List<Expense> getAllExpenses() {
        return List.copyOf(idVsExpense.values());
    }

    @Override
    public Expense getExpenseById(int id) {
        return idVsExpense.get(id);
    }
}
