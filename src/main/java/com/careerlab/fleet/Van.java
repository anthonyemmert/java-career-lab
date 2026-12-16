package com.careerlab.fleet;

public class Van extends Vehicle {

    private double cargoCapacity;
    private boolean highRoof;

    public Van(String vehicleNumber, String make, int mileage,
               int oilChangeDue, double maintenanceCost, boolean active,
               double cargoCapacity, boolean highRoof) {

        super(vehicleNumber, make, mileage, oilChangeDue,
                maintenanceCost, active);

        this.cargoCapacity = cargoCapacity;
        this.highRoof = highRoof;
    }


    public double getCargoCapacity() {
        return cargoCapacity;
    }

    public boolean isHighRoof() {
        return highRoof;
    }

    @Override
    public String getVehicleType() {
        return "Van";

    }

    @Override
    public String getSpecializedDetails(){
        return "Cargo Capacity: " + cargoCapacity +" cubic feet\n" +
         "High Roof: " + isHighRoof();
    }

}



