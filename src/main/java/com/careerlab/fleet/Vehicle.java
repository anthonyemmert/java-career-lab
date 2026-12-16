package com.careerlab.fleet;

public abstract class Vehicle {
    private String vehicleNumber;
    private String make;
    private int mileage;
    private int oilChangeDue;
    private double maintenanceCost;
    private boolean active;

    public Vehicle(String vehicleNumber, String make, int mileage,
                   int oilChangeDue, double maintenanceCost, boolean active) {
        this.vehicleNumber = vehicleNumber;
        this.make = make;
        this.mileage = mileage;
        this.oilChangeDue = oilChangeDue;
        this.maintenanceCost = maintenanceCost;
        this.active = active;
    }

    public abstract String getVehicleType();

    public abstract String getSpecializedDetails();

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getMake() {
        return make;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        if (mileage < 0){
            throw new IllegalArgumentException("Mileage cannot be negative.");

        }   else if (mileage < this.mileage){
            throw new IllegalArgumentException("Error: Mileage too low.");

        }   else {
            this.mileage = mileage;


        }
    }

    public int getOilChangeDue() {
        return oilChangeDue;
    }

    public void setOilChangeDue(int oilChangeDue) {
        if (oilChangeDue <= this.mileage){
            throw new IllegalArgumentException("Oil change due mileage must exceed current mileage.");

        }   else {
            this.oilChangeDue = oilChangeDue;


        }
    }


    public double getMaintenanceCost() {
        return maintenanceCost;
    }

    public boolean isActive() {
        return active;
    }

    public String getOilChangeStatus() {
        if (mileage >= oilChangeDue) {
            return "Oil change required";

        } else if (mileage >= oilChangeDue - 500) {
            return "Oil change approaching";

        } else {
            return "Oil change not required";
        }




    }

}
