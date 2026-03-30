package strategy.scheduling;

import models.ElevatorCar;

import java.util.List;

// O(n) — pick the nearest stop to minimize travel
public class ShortestSeekSchedulingStrategy implements TaskSchedulingStrategy {

    @Override
    public int getNextStop(ElevatorCar car) {
        List<Integer> stops = car.getStops();
        int currentFloor = car.getCurrentFloor();
        int nearest = stops.get(0);
        int minDistance = Math.abs(currentFloor - nearest);

        for (int i = 1; i < stops.size(); i++) {
            int distance = Math.abs(currentFloor - stops.get(i));
            if (distance < minDistance) {
                minDistance = distance;
                nearest = stops.get(i);
            }
        }
        return nearest;
    }
}
