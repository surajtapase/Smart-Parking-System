package repository;

import model.*;

import java.util.HashMap;
import java.util.Map;

public class ParkingRepository {

    private final ParkingLot parkingLot;
    private final Map<String, ParkingTicket> activeTickets = new HashMap<>();

    public ParkingRepository() {

        parkingLot = new ParkingLot("City Mall Parking");

        // Create 2 floors
        for (int f = 1; f <= 2; f++) {
            Floor floor = new Floor(f);

            // Add 3 Car spots per floor
            for (int i = 1; i <= 3; i++) {
                floor.addSpot(new ParkingSpot(i + (f * 10), SpotType.CAR, f));
            }

            // Add 2 Bike spots per floor
            for (int i = 1; i <= 2; i++) {
                floor.addSpot(new ParkingSpot(i + (f * 20), SpotType.MOTORCYCLE, f));
            }

            parkingLot.addFloor(floor);
        }
    }

    public ParkingLot getParkingLot() {
        return parkingLot;
    }

    public void saveTicket(ParkingTicket ticket) {
        activeTickets.put(ticket.getTicketId(), ticket);
    }

    public ParkingTicket getTicket(String ticketId) {
        return activeTickets.get(ticketId);
    }

    public void removeTicket(String ticketId) {
        activeTickets.remove(ticketId);
    }
}