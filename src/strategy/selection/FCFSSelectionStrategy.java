package strategy.selection;

import models.ElevatorCar;
import models.Request;

import java.util.List;

// O(n) — first available elevator
public class FCFSSelectionStrategy implements ElevatorSelectionStrategy {

    @Override
    public ElevatorCar selectElevator(List<ElevatorCar> elevators, Request request) {
        for (ElevatorCar car : elevators) {
            if (car.isAvailable() && !car.isOverWeight()) {
                return car;
            }
        }
        return null;
    }
}
