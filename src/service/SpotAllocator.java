package service;

import model.*;
import repository.ParkingRepository;

public class SpotAllocator {

    private final ParkingRepository repository;

    public SpotAllocator(ParkingRepository repository) {
        this.repository = repository;
    }

    public synchronized ParkingSpot allocateSpot(VehicleType vehicleType) {

        for (Floor floor : repository.getParkingLot().getFloors()) {

            for (ParkingSpot spot : floor.getSpots()) {

                if (spot.getStatus() == SpotStatus.AVAILABLE &&
                        spot.getSpotType().name().equals(vehicleType.name())) {

                    spot.occupy();
                    return spot;
                }
            }
        }

        throw new RuntimeException("No spot available for " + vehicleType);
    }
}