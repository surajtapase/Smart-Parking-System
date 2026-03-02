package model;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    private final String name;
    private final List<Floor> floors = new ArrayList<>();

    public ParkingLot(String name) {
        this.name = name;
    }

    public void addFloor(Floor floor) {
        floors.add(floor);
    }

    public List<Floor> getFloors() {
        return floors;
    }

    public String getName() {
        return name;
    }
}