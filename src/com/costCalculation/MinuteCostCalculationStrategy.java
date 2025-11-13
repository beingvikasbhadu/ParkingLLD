package com.costCalculation;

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
    public Double totalCost(Double price) {
        return price*(0.0133);
    }
}
