package com.car_rental.drivemonitor.model;

/**
 * POJO class for new Renter
 */
public class Renter {
    private String name;
    private String carId;
    private int speedLimit;

    // Empty constructor for Firebase

    public Renter(String name, String carId, int speedLimit) {
        this.name = name;
        this.carId = carId;
        this.speedLimit = speedLimit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCarId() {
        return carId;
    }

    public void setCarId(String carId) {
        this.carId = carId;
    }

    public int getSpeedLimit() {
        return speedLimit;
    }

    public void setSpeedLimit(int speedLimit) {
        this.speedLimit = speedLimit;
    }
}

