package com.costCalculation;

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
    public Double totalCost(Double price)
    {
        return price*(.6);
    }

}
