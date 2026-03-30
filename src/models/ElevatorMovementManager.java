package models;

import enums.ElevatorState;
import strategy.scheduling.TaskSchedulingStrategy;

public class ElevatorMovementManager {
    private final TaskSchedulingStrategy schedulingStrategy;

    public ElevatorMovementManager(TaskSchedulingStrategy schedulingStrategy) {
        this.schedulingStrategy = schedulingStrategy;
    }

    public void moveElevator(ElevatorCar car) {
        if (car.isOverWeight()) {
            System.out.println("  Elevator " + car.getId() + ": OVERWEIGHT! Cannot move.");
            return;
        }
        if (car.getState() == ElevatorState.MAINTENANCE) {
            System.out.println("  Elevator " + car.getId() + ": Under maintenance.");
            return;
        }
        if (!car.hasStops()) {
            car.setState(ElevatorState.IDLE);
            return;
        }

        // Scheduling strategy decides which stop to serve next
        int destination = schedulingStrategy.getNextStop(car);
        int current = car.getCurrentFloor();
        int step = (destination > current) ? 1 : -1;
        car.setState(step == 1 ? ElevatorState.MOVING_UP : ElevatorState.MOVING_DOWN);

        // Floor array: iterate floor by floor to simulate movement
        int[] floors = new int[Math.abs(destination - current) + 1];
        for (int i = 0; i < floors.length; i++) {
            floors[i] = current + (i * step);
        }

        for (int i = 1; i < floors.length; i++) {
            simulateDelay();
            car.getFloorSensor().setFloor(floors[i]); // pushes to car via observer
            System.out.println("  Elevator " + car.getId() + ": At floor " + car.getCurrentFloor());
        }

        // Arrived
        car.getStops().remove(Integer.valueOf(destination));
        car.getDoor().open();
        car.getDoor().close();

        if (!car.hasStops()) {
            car.setState(ElevatorState.IDLE);
        }
    }

    private void simulateDelay() {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
