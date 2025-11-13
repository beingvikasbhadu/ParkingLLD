package com.parkingspot;

import com.vehicle.VehicleType;

public class ParkingSpotManagerFactory {

    public static ParkingSpotManager getManager(VehicleType input)
    {
        switch(input)
        {
            case TWOWHEELER:
                return TwoWheelerParkingManager.getManager();
            case FOURWHEELER:
                return FourWheelerParkingManager.getManager();
            default:
                return null;
        }
    }
}
