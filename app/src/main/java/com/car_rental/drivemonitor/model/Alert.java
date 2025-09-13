package com.car_rental.drivemonitor.model;

/**
 * POJO class for Speed Violation alert from Renter
 */
public class Alert {
    private String carId;
    private String message;

    public Alert() { }

    public Alert(String carId, String message) {
        this.carId = carId;
        this.message = message;
    }

    public String getCarId() {
        return carId;
    }

    public void setCarId(String carId) {
        this.carId = carId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
