package models;

import enums.ElevatorState;
import observer.Observer;
import sensor.FloorSensor;
import sensor.WeightSensor;

import java.util.ArrayList;
import java.util.List;

public class ElevatorCar implements Observer {
    private final int id;
    private int currentFloor;
    private ElevatorState state;
    private double currentWeight;
    private double weightLimit;
    private final List<Integer> stops;
    private final Door door;
    private final FloorSensor floorSensor;
    private final WeightSensor weightSensor;

    public ElevatorCar(int id) {
        this(id, 700.0);
    }

    public ElevatorCar(int id, double weightLimit) {
        this.id = id;
        this.currentFloor = 0;
        this.state = ElevatorState.IDLE;
        this.currentWeight = 0;
        this.weightLimit = weightLimit;
        this.stops = new ArrayList<>();
        this.door = new Door(id);
        this.floorSensor = new FloorSensor();
        this.weightSensor = new WeightSensor();
        this.floorSensor.addObserver(this);
        this.weightSensor.addObserver(this);
    }

    @Override
    public void update(String sensorType, double value) {
        if (sensorType.equals(FloorSensor.SENSOR_TYPE)) {
            this.currentFloor = (int) value;
        } else if (sensorType.equals(WeightSensor.SENSOR_TYPE)) {
            this.currentWeight = value;
            if (isOverWeight()) {
                System.out.println("  Elevator " + id + ": OVERWEIGHT (" + currentWeight + "/" + weightLimit + "kg)");
            }
        }
    }

    public int getId() { return id; }
    public int getCurrentFloor() { return currentFloor; }
    public ElevatorState getState() { return state; }
    public void setState(ElevatorState state) { this.state = state; }
    public double getCurrentWeight() { return currentWeight; }
    public double getWeightLimit() { return weightLimit; }
    public void setWeightLimit(double limit) { this.weightLimit = limit; }
    public Door getDoor() { return door; }
    public FloorSensor getFloorSensor() { return floorSensor; }
    public WeightSensor getWeightSensor() { return weightSensor; }
    public List<Integer> getStops() { return stops; }

    public boolean isOverWeight() { return currentWeight > weightLimit; }
    public boolean isAvailable() { return state != ElevatorState.MAINTENANCE; }
    public boolean hasStops() { return !stops.isEmpty(); }

    public void addStop(int floor) {
        if (floor != currentFloor && !stops.contains(floor)) {
            stops.add(floor);
        }
    }

    @Override
    public String toString() {
        return "ElevatorCar{id=" + id + ", floor=" + currentFloor
                + ", state=" + state + ", weight=" + currentWeight + "/" + weightLimit + "kg}";
    }
}
