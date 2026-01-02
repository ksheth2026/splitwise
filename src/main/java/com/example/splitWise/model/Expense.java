package com.example.splitWise.model;

import com.example.splitWise.service.strategy.SplitStrategy;
import com.example.splitWise.service.strategy.SplitStrategyType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Expense {
    private String id;
    private String title;
    private String description;
    private double amount;
    private String userId;
    private String groupId;
    private SplitStrategyType splitStrategyType;
    private List<Double> percentage;
    private List<Double> absoluteAmount;
}
