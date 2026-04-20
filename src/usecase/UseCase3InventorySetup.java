import java.util.HashMap;
import java.util.Map;

// Main class
public class UseCase3InventorySetup {

    public static void main(String[] args) {

        // Step 1: Initialize inventory
        RoomInventory inventory = new RoomInventory();

        // Step 2: Register room types
        inventory.addRoomType("Single", 10);
        inventory.addRoomType("Double", 5);
        inventory.addRoomType("Suite", 2);

        // Step 3: Display initial state
        inventory.displayInventory();

        // Step 4: Simulate booking (reduce availability)
        System.out.println("\nBooking 2 Single rooms...");
        inventory.bookRoom("Single");
        inventory.bookRoom("Single");

        // Step 5: Simulate cancellation (increase availability)
        System.out.println("\nCancelling 1 Double room...");
        inventory.updateAvailability("Double", +1);

        // Step 6: Check specific availability
        System.out.println("\nAvailable Suites: " + inventory.getAvailability("Suite"));

        // Step 7: Display updated state
        inventory.displayInventory();
    }
}