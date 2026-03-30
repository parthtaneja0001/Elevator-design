import controller.ElevatorController;
import enums.Direction;
import enums.InternalButtonType;
import models.InternalButton;
import strategy.selection.ShortestSeekSelectionStrategy;
import strategy.scheduling.ShortestSeekSchedulingStrategy;

public class Main {
    public static void main(String[] args) {
        ElevatorController controller = ElevatorController.getInstance(
                3, 10,
                new ShortestSeekSelectionStrategy(),
                new ShortestSeekSchedulingStrategy()
        );

        System.out.println("=== Initial Status ===");
        controller.showStatus();

        System.out.println("\n=== Simulate Weight: 500kg in Elevator 1 ===");
        controller.simulateWeightChange(1, 500);

        System.out.println("\n=== External Request: Floor 5, UP ===");
        controller.handleExternalRequest(5, Direction.UP);

        System.out.println("\n=== External Request: Floor 3, DOWN ===");
        controller.handleExternalRequest(3, Direction.DOWN);

        System.out.println("\n=== Step 1 ===");
        controller.step();
        controller.showStatus();

        // Internal button: floor selection
        System.out.println("\n=== Internal Request: Elevator 1 -> Floor 8 ===");
        controller.handleInternalRequest(1, new InternalButton(8));

        System.out.println("\n=== Step 2 ===");
        controller.step();
        controller.showStatus();

        // Internal button: open door
        System.out.println("\n=== Internal Request: Elevator 1 -> Open Door ===");
        controller.handleInternalRequest(1, new InternalButton(InternalButtonType.OPEN_DOOR));

        // Internal button: close door
        System.out.println("\n=== Internal Request: Elevator 1 -> Close Door ===");
        controller.handleInternalRequest(1, new InternalButton(InternalButtonType.CLOSE_DOOR));

        // Overweight test
        System.out.println("\n=== Overweight: 800kg in Elevator 1 ===");
        controller.simulateWeightChange(1, 800);
        controller.handleInternalRequest(1, new InternalButton(9));
        System.out.println("\n=== Step 3 ===");
        controller.step();

        // Internal button: alarm
        System.out.println("\n=== Internal Request: Alarm Button ===");
        controller.handleInternalRequest(1, new InternalButton(InternalButtonType.ALARM));

        System.out.println("\n=== Maintenance: Elevator 2 ===");
        controller.setMaintenance(2, true);

        System.out.println("\n=== Final Status ===");
        controller.showStatus();
    }
}
