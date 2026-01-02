package com.example.splitWise.service.strategy;

import static com.example.splitWise.service.strategy.SplitStrategyType.*;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
public class SplitStrategyFactory {
    public static SplitStrategy getSplitStrategy(SplitStrategyType splitStrategyType) {
        if(splitStrategyType.equals(EQUAL)) {
            return new EqualSplitStrategy();
        } else if(splitStrategyType.equals(PERCENTAGE)) {
            return new PercentageSplitStrategy();
        } else if(splitStrategyType.equals(ABSOLUTE)) {
            return new AbsoluteSplitStrategy();
        }

        return null;
    }
}
