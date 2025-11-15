package com.exit;

import com.coordinate.Coordinate;
import com.costCalculation.CostCalculationStrategy;
import com.costCalculation.CostCalculationStrategyFactory;
import com.costCalculation.CostStrategy;
import com.parkingspot.ParkingSpot;
import com.ticket.Ticket;
import com.vehicle.Vehicle;

public class Exit {
    private String id;
    private CostCalculationStrategy costCalculation;
    private Coordinate coordinate;


    public Exit(Coordinate coordinate)
    {
        this.coordinate=coordinate;
    }

    public Boolean validateParking(Vehicle vehicle , Ticket ticket)
    {
        Vehicle parkedVehicle=ticket.getVehicle();

        if(parkedVehicle.getNumber().equals(vehicle.getNumber()) && parkedVehicle.getType()==vehicle.getType() && parkedVehicle.getOwner_name()==vehicle.getOwner_name())
            return true;
        else
            return false;
    }

    public void releaseParkingSpot(Ticket ticket)
    {
        ParkingSpot parkedSpot= ticket.getParkingSpot();
        parkedSpot.release();
    }

    public Double generateBill(Ticket ticket)
    {
        CostStrategy costStrategy=ticket.getCostStrategy();
        Double price=ticket.getParkingSpot().getPrice();

        return CostCalculationStrategyFactory.getStrategy(costStrategy).totalCost(price,ticket.getEntryTime());
    }

}
