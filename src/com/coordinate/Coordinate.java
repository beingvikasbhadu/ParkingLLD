package com.coordinate;

public class Coordinate {
    private Double X;
    private Double Y;

    public Coordinate(Double x, Double y) {
        X = x;
        Y = y;
    }

    public Double getX() {
        return X;
    }


    public Double getY() {
        return Y;
    }

    @Override
    public String toString() {
        return "Coordinate{" +
                "X=" + X +
                ", Y=" + Y +
                '}';
    }
}
