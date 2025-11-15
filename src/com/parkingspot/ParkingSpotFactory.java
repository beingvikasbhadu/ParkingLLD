package com.parkingspot;
import com.coordinate.Coordinate;
import com.vehicle.VehicleType;

public class ParkingSpotFactory {
    public ParkingSpot getParkingSpot(VehicleType input, Coordinate coordinate)
    {
        switch(input)
        {
            case TWOWHEELER:
                return new TwoWheelerParkingSpot(coordinate);
            case FOURWHEELER:
                return new FourWheelerParkingSpot(coordinate);
            default:
                return null;
        }
    }
}
