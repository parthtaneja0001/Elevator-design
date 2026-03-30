package controller;

import enums.Direction;
import enums.ElevatorState;
import enums.InternalButtonType;
import models.ElevatorCar;
import models.ElevatorMovementManager;
import models.InternalButton;
import models.Request;
import strategy.selection.ElevatorSelectionStrategy;
import strategy.scheduling.TaskSchedulingStrategy;

import java.util.ArrayList;
import java.util.List;

public class ElevatorController {
    private static ElevatorController instance;

    private final List<ElevatorCar> elevators;
    private final ElevatorMovementManager movementManager;
    private int totalFloors;
    private ElevatorSelectionStrategy selectionStrategy;

    private ElevatorController(int numElevators, int totalFloors,
                               ElevatorSelectionStrategy selectionStrategy,
                               TaskSchedulingStrategy schedulingStrategy) {
        this.totalFloors = totalFloors;
        this.selectionStrategy = selectionStrategy;
        this.movementManager = new ElevatorMovementManager(schedulingStrategy);
        this.elevators = new ArrayList<>();
        for (int i = 1; i <= numElevators; i++) {
            elevators.add(new ElevatorCar(i));
        }
    }

    public static ElevatorController getInstance(int numElevators, int totalFloors,
                                                  ElevatorSelectionStrategy selectionStrategy,
                                                  TaskSchedulingStrategy schedulingStrategy) {
        if (instance == null) {
            instance = new ElevatorController(numElevators, totalFloors, selectionStrategy, schedulingStrategy);
        }
        return instance;
    }

    public static ElevatorController getInstance() {
        return instance;
    }

    public void setSelectionStrategy(ElevatorSelectionStrategy strategy) {
        this.selectionStrategy = strategy;
    }

    public void handleExternalRequest(int floor, Direction direction) {
        if (floor < 0 || floor >= totalFloors) {
            System.out.println("Invalid floor: " + floor);
            return;
        }
        Request request = new Request(floor, direction);
        ElevatorCar selected = selectionStrategy.selectElevator(elevators, request);
        if (selected == null) {
            System.out.println("No elevator available for " + request);
            return;
        }
        System.out.println("Assigning Elevator " + selected.getId() + " to " + request);
        selected.addStop(floor);
    }

    public void handleInternalRequest(int elevatorId, InternalButton button) {
        ElevatorCar car = getElevatorById(elevatorId);
        if (car == null) {
            System.out.println("Invalid elevator id: " + elevatorId);
            return;
        }

        switch (button.getType()) {
            case FLOOR:
                int floor = button.getDestinationFloor();
                if (floor < 0 || floor >= totalFloors) {
                    System.out.println("Invalid floor: " + floor);
                    return;
                }
                car.addStop(floor);
                break;
            case OPEN_DOOR:
                car.getDoor().open();
                break;
            case CLOSE_DOOR:
                car.getDoor().close();
                break;
            case ALARM:
                triggerAlarm();
                break;
        }
    }

    public void simulateWeightChange(int elevatorId, double weight) {
        ElevatorCar car = getElevatorById(elevatorId);
        if (car != null) {
            car.getWeightSensor().setWeight(weight);
        }
    }

    public void step() {
        for (ElevatorCar car : elevators) {
            if (car.hasStops()) {
                movementManager.moveElevator(car);
            }
        }
    }

    public void triggerAlarm() {
        System.out.println("ALARM TRIGGERED! Stopping all elevators.");
        for (ElevatorCar car : elevators) {
            car.setState(ElevatorState.IDLE);
        }
    }

    public void setMaintenance(int elevatorId, boolean maintenance) {
        ElevatorCar car = getElevatorById(elevatorId);
        if (car != null) {
            car.setState(maintenance ? ElevatorState.MAINTENANCE : ElevatorState.IDLE);
            System.out.println("Elevator " + elevatorId + " maintenance: " + maintenance);
        }
    }

    public void addFloor() {
        totalFloors++;
        System.out.println("Floor added. Total floors: " + totalFloors);
    }

    public void showStatus() {
        for (ElevatorCar car : elevators) {
            System.out.println(car);
        }
    }

    private ElevatorCar getElevatorById(int id) {
        for (ElevatorCar car : elevators) {
            if (car.getId() == id) return car;
        }
        return null;
    }
}
