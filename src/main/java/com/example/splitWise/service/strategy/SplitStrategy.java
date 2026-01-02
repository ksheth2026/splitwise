package com.example.splitWise.service.strategy;

import java.util.List;
import java.util.Map;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
public interface SplitStrategy {
    public Map<String, Double> split(List<String> userIds, double amount, List<Double> percentages, List<Double> absoluteValues);
}
