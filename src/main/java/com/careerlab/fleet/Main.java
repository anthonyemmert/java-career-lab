package com.careerlab.fleet;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Vehicle van1 = new Vehicle("VAN-001", "Ford", 48250,
                48000, 515.49, true);

        Vehicle van2 = new Vehicle("VAN-002", "Chevrolet", 76300, 80000, 95.00, true);

        Vehicle van3 = new Vehicle("VAN-003", "Ram", 59750, 60000, 325.00, true);

        ArrayList<Vehicle> fleet = new ArrayList<>();
        fleet.add(van1);
        fleet.add(van2);
        fleet.add(van3);

        van1.setMileage(49000);
        van1.setOilChangeDue(54000);


        displayFleet(fleet);
        displayNeedsOilChange(fleet);

    }

    public static void displayFleet(ArrayList<Vehicle> fleet) {

        System.out.println("Total Vehicles: " + fleet.size() + "\n");

        for (Vehicle vehicle : fleet) {

            System.out.println("Vehicle: " + vehicle.getVehicleNumber());
            System.out.println("Make: " + vehicle.getMake());
            System.out.println("Mileage: " + vehicle.getMileage());
            System.out.println("Oil Change Status: " + vehicle.getOilChangeStatus() + '\n');
        }




}
    public static void displayNeedsOilChange(ArrayList<Vehicle> fleet) {

        System.out.println("Vehicles Requiring Oil Changes " + "\n");

        boolean found = false;

        for (Vehicle vehicle : fleet) {

            if (vehicle.getMileage() >= vehicle.getOilChangeDue()) {

                found = true;

                System.out.println("Vehicle: " + vehicle.getVehicleNumber());
                System.out.println("Mileage: " + vehicle.getMileage() + "\n");

            }

        }
        if (!found) {
            System.out.println("No vehicles currently require an oil change.");
        }
    }
}