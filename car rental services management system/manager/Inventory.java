package manager;

import entity.Vehicle;

public class Inventory {
    private Vehicle[] vehicles;

    public Inventory(int capacity) {
        vehicles = new Vehicle[capacity];
    }

    public void addVehicleAtFirstEmpty(Vehicle vehicle) {
        for(int i = 0; i < vehicles.length; i++) {
            if(vehicles[i] == null) {
                vehicles[i] = vehicle;
                return;
            }
        }
    }

    public void removeVehicleById(String id) {
        for(int i = 0; i < vehicles.length; i++) {
            if(vehicles[i] != null && vehicles[i].getVehicleId().equals(id)) {
                vehicles[i] = null;
                return;
            }
        }
    }

    public Vehicle[] getAll() {
        return vehicles;
    }
}