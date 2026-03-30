package sensor;

import observer.Observable;

public class WeightSensor extends Observable {
    public static final String SENSOR_TYPE = "WEIGHT";

    public void setWeight(double weight) {
        notifyObservers(SENSOR_TYPE, weight);
    }
}
