package com.parkingManager;

import com.costCalculation.CostStrategy;
import com.entry.Entry;
import com.exit.Exit;
import com.parkingspot.ParkingSpot;
import com.parkingspot.ParkingSpotManagerFactory;
import com.ticket.Ticket;
import com.vehicle.Vehicle;
import com.vehicle.VehicleType;

public class ParkingManager {
    private static ParkingManager obj;
    private ParkingManager(){}

    public static ParkingManager getObject()
    {
        if(obj==null)
            obj=new ParkingManager();
        return obj;
    }

    public void addTwoWheelerParkingSpot(ParkingSpot parkingSpot)
    {
        ParkingSpotManagerFactory.getManager(VehicleType.TWOWHEELER).add(parkingSpot);
    }

    public void addFourWheelerPakringSpot(ParkingSpot parkingSpot)
    {
        ParkingSpotManagerFactory.getManager(VehicleType.FOURWHEELER).add(parkingSpot);
    }

    public Ticket parkOnNearestParkingSpot(Entry entry, Vehicle vehicle, CostStrategy costStrategy)
    {
       ParkingSpot parkingSpot= entry.findNearestParkingSpot(vehicle);
       if(parkingSpot!=null)
       {
           parkingSpot.acquire(vehicle);
          return entry.generateTicket(vehicle,parkingSpot,costStrategy);
       }
       else
           throw new NullPointerException("No Parking Space Available");
    }

    public Ticket parkOnDefaultParkingSpot(Entry entry, Vehicle vehicle, CostStrategy costStrategy) throws Exception {
        ParkingSpot parkingSpot= entry.findDefaultParkingSpot(vehicle);
        if(parkingSpot!=null)
        {
            parkingSpot.acquire(vehicle);
            return entry.generateTicket(vehicle,parkingSpot,costStrategy);
        }
        else
            throw new Exception("No Parking Space Available");
    }

    public Double leave(Exit exit, Vehicle vehicle, Ticket ticket) throws Exception
    {
        if(exit.validateParking(vehicle,ticket))
        {
            exit.releaseParkingSpot(ticket);

           Double billCost= exit.generateBill(ticket);
           System.out.println("Bill is:"+billCost);
           return billCost;
        }
        else  throw new Exception("Details are not matching");
    }

}
