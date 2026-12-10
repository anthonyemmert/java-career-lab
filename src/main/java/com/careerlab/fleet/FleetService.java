package com.careerlab.fleet;
import java.util.ArrayList;

public class FleetService {

    private final ArrayList<Vehicle> fleet = new ArrayList<>();


    public void addVehicle(Vehicle vehicle) {

        fleet.add(vehicle);

    }


    public ArrayList<Vehicle> getFleet() {
        return fleet;
    }

}
