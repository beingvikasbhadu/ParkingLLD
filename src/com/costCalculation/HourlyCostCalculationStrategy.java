package com.costCalculation;

import java.time.LocalDateTime;

public class HourlyCostCalculationStrategy implements CostCalculationStrategy {
    private  static HourlyCostCalculationStrategy obj;
    private HourlyCostCalculationStrategy(){}

    public static CostCalculationStrategy getObject()
    {
        if(obj==null)
            obj=new HourlyCostCalculationStrategy();
        return obj;
    }
    @Override
    public Double totalCost(Double price,LocalDateTime entryTime)
    {
        long hoursPassed = java.time.Duration.between(entryTime, LocalDateTime.now()).toHours();
        return price*(.6)*hoursPassed;
    }

}
