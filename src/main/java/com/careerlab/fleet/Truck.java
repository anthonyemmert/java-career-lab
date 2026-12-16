package com.careerlab.fleet;

public class Truck extends Vehicle {

    private double towingCapacity;
    private boolean fourWheelDrive;

    public Truck(String vehicleNumber, String make, int mileage,
                 int oilChangeDue, double maintenanceCost, boolean active,
                 double towingCapacity, boolean fourWheelDrive) {

        super(vehicleNumber, make, mileage, oilChangeDue,
                maintenanceCost, active);

        this.towingCapacity = towingCapacity;
        this.fourWheelDrive = fourWheelDrive;
    }


    public double getTowingCapacity() {
        return towingCapacity;
    }

    public boolean isFourWheelDrive() {
        return fourWheelDrive;
    }

    @Override
    public String getVehicleType() {
        return "Truck";
    }

    @Override
    public String getSpecializedDetails(){
        return "Towing Capacity: " + towingCapacity +" lbs\n" +
                "Four-Wheel Drive: " + isFourWheelDrive();
    }

}

