package com.costCalculation;

import java.time.LocalDateTime;

public interface CostCalculationStrategy {
    public Double totalCost(Double price, LocalDateTime entryTime);
}
