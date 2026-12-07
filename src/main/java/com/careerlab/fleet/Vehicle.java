package com.careerlab.fleet;

public class Vehicle {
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
            System.out.println("Error: Mileage cannot be negative.");

        }   else if (mileage < this.mileage){
            System.out.println("Error: Mileage too low.");

        }   else {
            this.mileage = mileage;


        }
    }

    public int getOilChangeDue() {
        return oilChangeDue;
    }

    public void setOilChangeDue(int oilChangeDue) {
        if (oilChangeDue <= this.mileage){
            System.out.println("Error:  Oil change due mileage must exceed current mileage.");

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
