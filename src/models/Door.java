package models;

public class Door {
    private final int elevatorId;
    private boolean open;

    public Door(int elevatorId) {
        this.elevatorId = elevatorId;
        this.open = false;
    }

    public boolean isOpen() { return open; }

    public void open() {
        open = true;
        System.out.println("  Elevator " + elevatorId + ": Doors opening");
    }

    public void close() {
        open = false;
        System.out.println("  Elevator " + elevatorId + ": Doors closing");
    }
}
