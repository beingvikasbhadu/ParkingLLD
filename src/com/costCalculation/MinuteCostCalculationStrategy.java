package com.costCalculation;

import java.time.Duration;
import java.time.LocalDateTime;

public class MinuteCostCalculationStrategy implements CostCalculationStrategy {
    private  static MinuteCostCalculationStrategy obj;
    private MinuteCostCalculationStrategy(){}

    public static CostCalculationStrategy getObject()
    {
        if(obj==null)
            obj=new MinuteCostCalculationStrategy();
        return obj;
    }
    @Override
    public Double totalCost(Double price, LocalDateTime entryTime) {
        long minutes = Duration.between(entryTime ,LocalDateTime.now()).toMinutes() % 60;
        return price*(0.00133)*minutes;
    }
}
