package com.parkingspot;

import com.coordinate.Coordinate;

public class TwoWheelerParkingSpot extends ParkingSpot{
    public TwoWheelerParkingSpot(Coordinate coordinate) {
        this.price = 100.0;
        this.coordinate = coordinate;
    }
}
