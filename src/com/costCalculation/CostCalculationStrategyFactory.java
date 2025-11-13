package com.costCalculation;

public class CostCalculationStrategyFactory {
    public static CostCalculationStrategy getStrategy(CostStrategy input) {
        switch (input)
        {
            case HOURLY:
                return  HourlyCostCalculationStrategy.getObject();
            case MINUTLY:
                return MinuteCostCalculationStrategy.getObject();
            default:
                return null;

        }
    }
}
