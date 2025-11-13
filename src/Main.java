import com.coordinate.Coordinate;
import com.costCalculation.CostStrategy;
import com.entry.Entry;
import com.exit.Exit;
import com.parkingManager.ParkingManager;
import com.parkingspot.FourWheelerParkingSpot;
import com.parkingspot.ParkingSpot;
import com.parkingspot.TwoWheelerParkingSpot;
import com.ticket.Ticket;
import com.vehicle.Vehicle;
import com.vehicle.VehicleType;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            ParkingManager parkingManager = ParkingManager.getObject();
            Coordinate coordinate1 = new Coordinate(0.0, 0.0);
            Coordinate coordinate2 = new Coordinate(1.0, 0.0);
            Coordinate coordinate3 = new Coordinate(2.0, 0.0);

            Coordinate coordinate4 = new Coordinate(0.0, 1.0);
            Coordinate coordinate5 = new Coordinate(2.0, 1.0);

            Coordinate coordinate6 = new Coordinate(2.0, 2.0);
            Coordinate coordinate7 = new Coordinate(2.0, 2.0);
            Coordinate coordinate8 = new Coordinate(2.0, 2.0);

            parkingManager.addTwoWheelerParkingSpot(new TwoWheelerParkingSpot(coordinate1));
            parkingManager.addTwoWheelerParkingSpot(new TwoWheelerParkingSpot(coordinate4));
            parkingManager.addTwoWheelerParkingSpot(new TwoWheelerParkingSpot(coordinate6));

            parkingManager.addFourWheelerPakringSpot(new FourWheelerParkingSpot(coordinate3));
            parkingManager.addFourWheelerPakringSpot(new FourWheelerParkingSpot(coordinate5));
            parkingManager.addFourWheelerPakringSpot(new FourWheelerParkingSpot(coordinate8));

            Entry entry1 = new Entry(coordinate7);
            Exit exit1 = new Exit(coordinate2);

            Vehicle vehicle1 = new Vehicle("DL0235", "Pradeep kumar", VehicleType.FOURWHEELER);
         Ticket ticket1= parkingManager.parkOnNearestParkingSpot(entry1,vehicle1, CostStrategy.HOURLY);



            parkingManager.leave(exit1,vehicle1,ticket1);
            Vehicle vehicle2 = new Vehicle("HR0256", "Dharmendra Shankhla", VehicleType.FOURWHEELER);
            Ticket  ticket2=parkingManager.parkOnNearestParkingSpot(entry1,vehicle2, CostStrategy.MINUTLY);

        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}