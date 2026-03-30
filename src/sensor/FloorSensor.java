package sensor;

import observer.Observable;

public class FloorSensor extends Observable {
    public static final String SENSOR_TYPE = "FLOOR";

    public void setFloor(int floor) {
        notifyObservers(SENSOR_TYPE, floor);
    }
}
