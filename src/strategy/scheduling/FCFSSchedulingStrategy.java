package strategy.scheduling;

import models.ElevatorCar;

// O(1) — process stops in order received
public class FCFSSchedulingStrategy implements TaskSchedulingStrategy {

    @Override
    public int getNextStop(ElevatorCar car) {
        return car.getStops().get(0);
    }
}
