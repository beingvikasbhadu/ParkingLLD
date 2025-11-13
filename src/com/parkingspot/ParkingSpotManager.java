package com.parkingspot;

import java.util.ArrayList;
import java.util.List;
import com.coordinate.Coordinate;

public abstract class ParkingSpotManager {
    private List<ParkingSpot> parkingSpots = new ArrayList<>();

    public void add(ParkingSpot parkingSpot) {
        parkingSpots.add(parkingSpot);
    }

    public void remove(ParkingSpot parkingSpot) {
        parkingSpots.remove(parkingSpot);
    }

    public ParkingSpot findNearestCoordinatedParkingSpot(Coordinate coordinate) {
        Double x_coordinate = coordinate.getX();
        Double y_coordinate = coordinate.getY();

        ParkingSpot nearestParkingSpot = null;
        Double minimumDisatnce = Double.MAX_VALUE;
        for (ParkingSpot parkingSpot : parkingSpots) {
            if (parkingSpot.isAvailable()) {
                Coordinate parkingSpotCoordinate = parkingSpot.getCoordinate();
                Double x_value = parkingSpotCoordinate.getX();
                Double y_value = parkingSpotCoordinate.getY();
                Double distance = Math.sqrt(Math.pow(x_value - x_coordinate, 2) + Math.pow(y_value - y_coordinate, 2));

                if (distance < minimumDisatnce) {
                    minimumDisatnce = distance;
                    nearestParkingSpot = parkingSpot;
                }
            }
        }

        return nearestParkingSpot;

    }

    public ParkingSpot findDefaultParkingSpot() {


        ParkingSpot defaultParkingSpot = null;

        for (ParkingSpot parkingSpot : parkingSpots) {
            if (parkingSpot.isAvailable()) {
                defaultParkingSpot = parkingSpot;
                break;
            }
        }

        return defaultParkingSpot;

    }
}
