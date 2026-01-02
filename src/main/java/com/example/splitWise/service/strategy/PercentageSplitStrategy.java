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
public class PercentageSplitStrategy implements SplitStrategy {

    @Override
    public Map<String, Double> split(List<String> userIds, double amount, List<Double> percentages, List<Double> absoluteValues) {
        Map<String, Double> userIdVsSplitAmount = new HashMap<>();
        for (int i = 0; i < userIds.size(); i++) {
            userIdVsSplitAmount.put(userIds.get(i), (amount * percentages.get(i) / 100));
        }

        return userIdVsSplitAmount;
    }
}
