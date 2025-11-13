package com.parkingspot;
import com.coordinate.Coordinate;
public class ParkingSpotFactory {
    public ParkingSpot getParkingSpot(String input, Coordinate coordinate)
    {
        switch(input)
        {
            case "TwoWheeler":
                return new TwoWheelerParkingSpot(coordinate);
            case "FourWheeler":
                return new FourWheelerParkingSpot(coordinate);
            default:
                return null;
        }
    }
}
