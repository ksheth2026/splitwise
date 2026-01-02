package com.example.splitWise.service;

import com.example.splitWise.model.Expense;
import com.example.splitWise.model.Group;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
public interface GroupService {
    public Group createGroup(Group group);
    public Group addUser(String groupId, String userId);
    public Group getGroup(String groupId);
    public void addExpense(String groupId, Expense expense);
}
