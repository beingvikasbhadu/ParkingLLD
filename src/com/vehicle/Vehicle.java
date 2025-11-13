package com.vehicle;

public class Vehicle {
    private String number;
    private String owner_name;
    private VehicleType type;

    public Vehicle(String number, String owner_name, VehicleType type) {
        this.number = number;
        this.owner_name = owner_name;
        this.type = type;
    }

    public String getNumber() {
        return number;
    }


    public String getOwner_name() {
        return owner_name;
    }



    public VehicleType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "number='" + number + '\'' +
                ", owner_name='" + owner_name + '\'' +
                ", type=" + type +
                '}';
    }
}
