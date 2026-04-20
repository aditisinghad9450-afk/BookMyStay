package usecase;

import service.RoomInventory;

import java.util.*;

// Cancellation Service
class CancellationService {

    private RoomInventory inventory;

    // Track allocated rooms (same as UC6 concept)
    private Map<String, Set<String>> allocationMap;

    // Track cancelled room IDs (rollback stack)
    private Stack<String> rollbackStack;

    public CancellationService(RoomInventory inventory,
                               Map<String, Set<String>> allocationMap) {
        this.inventory = inventory;
        this.allocationMap = allocationMap;
        this.rollbackStack = new Stack<>();
    }

    // Cancel booking
    public void cancelBooking(String roomType, String roomId) {

        System.out.println("\nCancelling model.Room ID: " + roomId);

        // Step 1: Validate existence
        if (!allocationMap.containsKey(roomType) ||
                !allocationMap.get(roomType).contains(roomId)) {

            System.out.println("Invalid or already cancelled booking!");
            return;
        }

        // Step 2: Remove allocation
        allocationMap.get(roomType).remove(roomId);

        // Step 3: Push to rollback stack
        rollbackStack.push(roomId);

        // Step 4: Restore inventory
        inventory.updateAvailability(roomType, +1);

        // Step 5: Confirm cancellation
        System.out.println("Cancellation successful for model.Room ID: " + roomId);
    }

    // Show rollback stack
    public void displayRollbackStack() {
        System.out.println("\nRollback Stack (recent cancellations):");
        for (String id : rollbackStack) {
            System.out.println(id);
        }
    }
}

// Main class
public class UseCase10BookingCancellation {

    public static void main(String[] args) {

        // Setup inventory
        RoomInventory inventory = new RoomInventory();
        inventory.addRoomType("Single", 1);
        inventory.addRoomType("Double", 1);

        // Simulate allocation (from Use Case 6)
        Map<String, Set<String>> allocationMap = new HashMap<>();

        allocationMap.put("Single", new HashSet<>());
        allocationMap.put("Double", new HashSet<>());

        allocationMap.get("Single").add("SI-1");
        allocationMap.get("Double").add("DO-1");

        // Reduce inventory as if booked
        inventory.updateAvailability("Single", -1);
        inventory.updateAvailability("Double", -1);

        // Show initial state
        inventory.displayInventory();

        // Cancellation service
        CancellationService service =
                new CancellationService(inventory, allocationMap);

        // Valid cancellation
        service.cancelBooking("Single", "SI-1");

        // Invalid cancellation
        service.cancelBooking("Single", "SI-1");

        // Show rollback stack
        service.displayRollbackStack();

        // Final inventory state
        inventory.displayInventory();
    }
}