package service;

import model.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;

public class FeeCalculator {

    public double calculateFee(LocalDateTime entry, LocalDateTime exit, VehicleType type) {

        long hours = Math.max(1,
                (long) Math.ceil(Duration.between(entry, exit).toMinutes() / 60.0));

        double rate = switch (type) {
            case MOTORCYCLE -> 20;
            case CAR -> 50;
            case BUS -> 100;
        };

        return hours * rate;
    }
}