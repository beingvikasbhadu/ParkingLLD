package com.parkingspot;

import com.coordinate.Coordinate;

public class FourWheelerParkingSpot extends ParkingSpot{
    public FourWheelerParkingSpot(Coordinate coordinate) {
        this.price = 200.0;
        this.coordinate = coordinate;
    }
}
