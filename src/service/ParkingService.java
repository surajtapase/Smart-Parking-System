package service;

import model.*;
import repository.ParkingRepository;

import java.time.LocalDateTime;
import java.util.UUID;

public class ParkingService {

    private final ParkingRepository repository;
    private final SpotAllocator allocator;
    private final FeeCalculator feeCalculator;

    public ParkingService() {
        this.repository = new ParkingRepository();
        this.allocator = new SpotAllocator(repository);
        this.feeCalculator = new FeeCalculator();
    }

    public String checkIn(Vehicle vehicle) {

        ParkingSpot spot = allocator.allocateSpot(vehicle.getVehicleType());
        String ticketId = UUID.randomUUID().toString();

        ParkingTicket ticket = new ParkingTicket(ticketId, vehicle, spot);
        repository.saveTicket(ticket);

        System.out.println("Vehicle parked at Floor: "
                + spot.getFloorNumber()
                + " | Spot: "
                + spot.getSpotId());

        return ticketId;
    }

    public void checkOut(String ticketId) {

        ParkingTicket ticket = repository.getTicket(ticketId);

        if (ticket == null) {
            throw new RuntimeException("Invalid Ticket ID");
        }

        double amount = feeCalculator.calculateFee(
                ticket.getEntryTime(),
                LocalDateTime.now(),
                ticket.getVehicle().getVehicleType()
        );

        ticket.closeTicket(amount);
        ticket.getParkingSpot().free();

        // Optional: Instead of removing, keep history (better design)
        // repository.removeTicket(ticketId);

        System.out.println("Vehicle exited from Floor: "
                + ticket.getParkingSpot().getFloorNumber()
                + " | Spot: "
                + ticket.getParkingSpot().getSpotId());

        System.out.println("Total amount: ₹" + amount);
    }
}