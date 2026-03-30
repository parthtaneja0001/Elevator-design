package strategy.selection;

import models.ElevatorCar;
import models.Request;

import java.util.List;

// O(n) — closest available elevator to the requested floor
public class ShortestSeekSelectionStrategy implements ElevatorSelectionStrategy {

    @Override
    public ElevatorCar selectElevator(List<ElevatorCar> elevators, Request request) {
        ElevatorCar best = null;
        int minDistance = Integer.MAX_VALUE;

        for (ElevatorCar car : elevators) {
            if (!car.isAvailable() || car.isOverWeight()) continue;

            int distance = Math.abs(car.getCurrentFloor() - request.getFloor());
            if (distance < minDistance) {
                minDistance = distance;
                best = car;
            }
        }
        return best;
    }
}
