package com.entry;

import com.coordinate.Coordinate;
import com.costCalculation.CostCalculationStrategy;
import com.costCalculation.CostStrategy;
import com.parkingspot.*;
import com.ticket.Ticket;
import com.vehicle.Vehicle;
import com.vehicle.VehicleType;

import java.util.UUID;

public class Entry {
    private String id;
    private Coordinate coordinate;


    public Entry(Coordinate coordinate) {
        this.coordinate = coordinate;
        this.id = UUID.randomUUID().toString();

    }

    public ParkingSpot findNearestParkingSpot(Vehicle vehicle)
    {

            return ParkingSpotManagerFactory.getManager(vehicle.getType()).findNearestCoordinatedParkingSpot(this.coordinate);

    }

    public ParkingSpot findDefaultParkingSpot(Vehicle vehicle)
    {

            return ParkingSpotManagerFactory.getManager(vehicle.getType()).findDefaultParkingSpot();

    }
    //public void acquireParkingSpot(ParkingSpot parkingSpot, Vehicle vehicle)
//    {
//        parkingSpot.acquire(vehicle);
//    }

    public Ticket generateTicket(Vehicle vehicle, ParkingSpot parkingSpot, CostStrategy costStrategy)
    {
        return new Ticket(vehicle,parkingSpot,costStrategy);
    }
}
