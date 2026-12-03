package com.careerlab.fleet;

public class Main {
    public static void main(String[] args) {

        Vehicle van1 = new Vehicle("VAN-001", "Ford", 48250,
                48000, 515.49, true);

        Vehicle van2 = new Vehicle("VAN-002", "Chevrolet", 76300, 80000, 95.00, true);

        Vehicle van3 = new Vehicle("VAN-003", "Ram", 59750, 60000, 325.00, true);

        System.out.println("Vehicle: " + van1.getVehicleNumber());
        System.out.println("Make: " + van1.getMake());
        System.out.println("Mileage: " + van1.getMileage());
        System.out.println("Oil Change Due: " + van1.getOilChangeDue());
        System.out.println("Maintenance Cost: $" + van1.getMaintenanceCost());
        System.out.println("Active: " + van1.isActive());
        System.out.println("Oil Change Status: " + van1.getOilChangeStatus()+ "\n");


        System.out.println("Vehicle: " + van2.getVehicleNumber());
        System.out.println("Make: " + van2.getMake());
        System.out.println("Mileage: " + van2.getMileage());
        System.out.println("Oil Change Due: " + van2.getOilChangeDue());
        System.out.println("Maintenance Cost: $" + van2.getMaintenanceCost());
        System.out.println("Active: " + van2.isActive());
        System.out.println("Oil Change Status: " + van2.getOilChangeStatus() + "\n");

        System.out.println("Vehicle: " + van3.getVehicleNumber());
        System.out.println("Oil Change Status: " + van3.getOilChangeStatus());


    }
}