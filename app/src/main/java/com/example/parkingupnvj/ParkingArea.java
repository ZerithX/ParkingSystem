package com.example.parkingupnvj;

import java.io.Serializable;

public class ParkingArea implements Serializable {

    public static final String TYPE_CAR = "Car";
    public static final String TYPE_MOTOR = "Motorcycle";

    private String parkingName;
    private String location;
    private String vehicleType;
    private int availableSlots;
    private int totalSlots;
    private boolean isAvailable;

    public ParkingArea(String parkingName, String location, String vehicleType,
                       int availableSlots, int totalSlots) {
        this.parkingName = parkingName;
        this.location = location;
        this.vehicleType = vehicleType;
        this.availableSlots = availableSlots;
        this.totalSlots = totalSlots;
        this.isAvailable = availableSlots > 0;
    }

    public String getParkingName() { return parkingName; }
    public String getLocation() { return location; }
    public String getVehicleType() { return vehicleType; }
    public int getAvailableSlots() { return availableSlots; }
    public int getTotalSlots() { return totalSlots; }
    public boolean isAvailable() { return isAvailable; }

    public String getSlotDisplay() {
        return availableSlots + " / " + totalSlots;
    }
}
