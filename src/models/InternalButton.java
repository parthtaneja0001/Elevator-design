package models;

import enums.InternalButtonType;

public class InternalButton {
    private final InternalButtonType type;
    private final int destinationFloor; // only used when type is FLOOR

    public InternalButton(int destinationFloor) {
        this.type = InternalButtonType.FLOOR;
        this.destinationFloor = destinationFloor;
    }

    public InternalButton(InternalButtonType type) {
        this.type = type;
        this.destinationFloor = -1;
    }

    public InternalButtonType getType() { return type; }
    public int getDestinationFloor() { return destinationFloor; }
}
