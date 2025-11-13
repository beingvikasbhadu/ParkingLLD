package com.ticket;

import com.costCalculation.CostCalculationStrategy;
import com.costCalculation.CostStrategy;
import com.parkingspot.ParkingSpot;
import com.vehicle.Vehicle;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private String id;
    private Vehicle vehicle;
    private LocalDateTime entryTime;
    private ParkingSpot parkingSpot;
    private CostStrategy costStrategy;


    public Ticket(Vehicle vehicle,ParkingSpot parkingSpot, CostStrategy costStrategy) {
        this.id = UUID.randomUUID().toString();
        this.entryTime = LocalDateTime.now();
        this.vehicle = vehicle;
        this.parkingSpot=parkingSpot;
        this.costStrategy=costStrategy;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public CostStrategy getCostStrategy() {
        return costStrategy;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id='" + id + '\'' +
                ", vehicle=" + vehicle +
                ", entryTime=" + entryTime +
                '}';
    }

}
