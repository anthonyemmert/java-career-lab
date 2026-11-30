package com.careerlab.fleet;

public class Main {
    public static void main(String[] args) {
        String vehicleNumber = "VAN-001";
        int mileage = 48250;
        String make = "Ford";
        double maintenanceCost = 515.49;
        boolean active = true;
        int oilChangeDue = 48000;


        System.out.println("Vehicle: " + vehicleNumber);
        System.out.println("Mileage: " + mileage);
        System.out.println("Make: " + make);
        System.out.println("Maintenance Cost: $" + maintenanceCost);
        System.out.println("Active: " + active);

        if (mileage >= oilChangeDue) {
            System.out.println("Oil change required");
        } else if (mileage >= oilChangeDue -500) {
            System.out.println("Oil change approaching");
        }
            else {
                System.out.print("Oil change not required");

        }
    }
}