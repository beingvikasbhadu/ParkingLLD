package com.parkingspot;

public class FourWheelerParkingManager extends ParkingSpotManager{
    private static ParkingSpotManager obj=null;

    private FourWheelerParkingManager(){}

    public static ParkingSpotManager getManager()
    {
        if(obj==null)
            obj=new FourWheelerParkingManager();
        return obj;
    }
}
