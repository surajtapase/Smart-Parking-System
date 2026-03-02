package app;

import model.Vehicle;
import model.VehicleType;
import service.ParkingService;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        ParkingService parkingService = new ParkingService();
        List<String> tickets = new ArrayList<>();

        System.out.println("========== ADDING CARS ==========");
        // We have 6 total car spots (3 per floor × 2 floors)
        for (int i = 1; i <= 7; i++) {
            try {
                Vehicle car = new Vehicle("CAR-" + i, VehicleType.CAR);
                String ticketId = parkingService.checkIn(car);
                tickets.add(ticketId);
            } catch (Exception e) {
                System.out.println("CAR-" + i + " failed: " + e.getMessage());
            }
        }

        System.out.println("\n========== ADDING BIKES ==========");
        // We have 4 total bike spots (2 per floor × 2 floors)
        for (int i = 1; i <= 5; i++) {
            try {
                Vehicle bike = new Vehicle("BIKE-" + i, VehicleType.MOTORCYCLE);
                String ticketId = parkingService.checkIn(bike);
                tickets.add(ticketId);
            } catch (Exception e) {
                System.out.println("BIKE-" + i + " failed: " + e.getMessage());
            }
        }

        Thread.sleep(2000);

        System.out.println("\n========== CHECKING OUT FIRST 2 VEHICLES ==========");
        for (int i = 0; i < 2 && i < tickets.size(); i++) {
            parkingService.checkOut(tickets.get(i));
        }

        System.out.println("\n========== ADDING NEW CARS AFTER CHECKOUT ==========");
        for (int i = 8; i <= 9; i++) {
            try {
                Vehicle car = new Vehicle("CAR-" + i, VehicleType.CAR);
                parkingService.checkIn(car);
            } catch (Exception e) {
                System.out.println("CAR-" + i + " failed: " + e.getMessage());
            }
        }
    }
}