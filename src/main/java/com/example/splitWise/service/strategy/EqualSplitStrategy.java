package com.example.splitWise.service.strategy;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
@Service
public class EqualSplitStrategy implements SplitStrategy {
    @Override
    public Map<String, Double> split(List<String> userIds, double amount, List<Double> percentages, List<Double> absoluteValues) {
        Map<String, Double> userIdVsSplitAmount = new HashMap<>();
        int cnt = userIds.size();

        for(String userId : userIds) {
            userIdVsSplitAmount.put(userId, amount/cnt);
        }
        return userIdVsSplitAmount;
    }
}
