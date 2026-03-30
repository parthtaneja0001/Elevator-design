package strategy.scheduling;

import models.ElevatorCar;

public interface TaskSchedulingStrategy {
    int getNextStop(ElevatorCar car);
}
