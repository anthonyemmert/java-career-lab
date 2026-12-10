package com.careerlab.fleet;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Vehicle van1 = new Vehicle("VAN-001", "Ford", 48250,
                48000, 515.49, true);

        Vehicle van2 = new Vehicle("VAN-002", "Chevrolet", 76300, 80000, 95.00, true);

        Vehicle van3 = new Vehicle("VAN-003", "Ram", 59750, 60000, 325.00, true);

        FleetService service = new FleetService();

        service.addVehicle(van1);
        service.addVehicle(van2);
        service.addVehicle(van3);

        ArrayList<Vehicle> fleet = service.getFleet();


        van1.setMileage(49000);
        van1.setOilChangeDue(54000);

        try {
            van1.setOilChangeDue(48000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error " + e.getMessage());
        }

        System.out.println("Next oil change: " + van1.getOilChangeDue());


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