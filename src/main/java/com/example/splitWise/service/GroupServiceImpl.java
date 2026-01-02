package com.example.splitWise.service;

import com.example.splitWise.model.Expense;
import com.example.splitWise.model.Group;
import com.example.splitWise.service.strategy.SplitStrategy;
import com.example.splitWise.service.strategy.SplitStrategyFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
@Service
public class GroupServiceImpl implements GroupService {
    private Map<String, Group> idVsGroup = new HashMap<>();
    private final OweService oweService;

    public GroupServiceImpl(OweService oweService) {
        this.oweService = oweService;
    }

    @Override
    public Group createGroup(Group group) {
        idVsGroup.put(group.getId(), group);
        return group;
    }

    @Override
    public Group addUser(String groupId, String userId) {
        Group group = idVsGroup.get(groupId);
        if (group == null) {
            System.out.println("[Error][GroupService] Group not found");
            return null;
        }

        group.addUserId(userId);

        return group;
    }

    @Override
    public Group getGroup(String groupId) {
        return idVsGroup.get(groupId);
    }

    @Override
    public void addExpense(String groupId, Expense expense) {
        Group group = idVsGroup.get(groupId);
        if (group == null) {
            System.out.println("[Error][GroupService] Group not found");
            return;
        }
        group.addExpenseId(expense.getId());

        SplitStrategy splitStrategy = SplitStrategyFactory.getSplitStrategy(expense.getSplitStrategyType());
        Map<String, Double> userIdVsSplitAmount = splitStrategy.split(group.getUserIds(), expense.getAmount(), expense.getPercentage(), expense.getAbsoluteAmount());
        userIdVsSplitAmount.remove(expense.getUserId());

        for(Map.Entry<String, Double> entry : userIdVsSplitAmount.entrySet()) {
            oweService.updateOwe(expense.getUserId(), entry.getKey(), entry.getValue());
        }
    }
}
