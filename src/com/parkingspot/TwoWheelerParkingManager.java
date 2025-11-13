package com.parkingspot;

public class TwoWheelerParkingManager extends ParkingSpotManager{
     private static ParkingSpotManager obj=null;

     private TwoWheelerParkingManager(){}

    public static ParkingSpotManager getManager()
    {
        if(obj==null)
             obj=new TwoWheelerParkingManager();
        return obj;
    }
}
