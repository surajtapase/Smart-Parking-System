package model;

public class ParkingSpot {

    private final int spotId;
    private final SpotType spotType;
    private final int floorNumber;
    private SpotStatus status;

    public ParkingSpot(int spotId, SpotType spotType, int floorNumber) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.floorNumber = floorNumber;
        this.status = SpotStatus.AVAILABLE;
    }

    public int getSpotId() {
        return spotId;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public SpotStatus getStatus() {
        return status;
    }

    public void occupy() {
        this.status = SpotStatus.OCCUPIED;
    }

    public void free() {
        this.status = SpotStatus.AVAILABLE;
    }
}