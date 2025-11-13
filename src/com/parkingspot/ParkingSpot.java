package com.parkingspot;
import com.coordinate.Coordinate;
import com.vehicle.Vehicle;

import java.util.UUID;

public abstract class ParkingSpot {
    private String id;
    private Boolean isAvailable;
    private Vehicle vehicle;
    protected Double price;
    protected Coordinate coordinate;

    public ParkingSpot()
    {
        id=UUID.randomUUID().toString();
        isAvailable=true;
        vehicle=null;
        price=10.0;
        coordinate=null;
    }

    public String getId() {
        return id;
    }


    public Boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailability(Boolean available) {
        isAvailable = available;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Double getPrice() {
        return price;
    }


    public Coordinate getCoordinate() {
        return coordinate;
    }


    public void acquire(Vehicle vehicle)
    {
        System.out.println("Vehicle"+vehicle+"---parked at:"+this.coordinate);
        this.vehicle=vehicle;
        isAvailable=false;
    }

    public void release()
    {
        System.out.println("Vehicle"+vehicle+"---leaved from:"+this.coordinate);
        this.vehicle=null;
        isAvailable=true;
    }
}
