package usecase;

import service.RoomInventory;
import util.BookingRequestQueue;

import java.util.*;
// Booking Service (CORE LOGIC)
class BookingService {

    private RoomInventory inventory;

    // Track all allocated room IDs globally
    private Set<String> allocatedRoomIds;

    // Track room type -> assigned IDs
    private HashMap<String, Set<String>> allocationMap;

    private int roomCounter = 1;

    public BookingService(RoomInventory inventory) {
        this.inventory = inventory;
        this.allocatedRoomIds = new HashSet<>();
        this.allocationMap = new HashMap<>();
    }

    // Process queue
    public void processRequests(BookingRequestQueue queue) {

        while (!queue.isEmpty()) {

            Reservation request = queue.getNextRequest();

            String type = request.getRoomType();
            String guest = request.getGuestName();

            System.out.println("\nProcessing request: " + guest + " -> " + type);

            // Step 1: Check availability
            if (inventory.getAvailability(type) <= 0) {
                System.out.println("No rooms available for " + type);
                continue;
            }

            // Step 2: Generate unique room ID
            String roomId = generateRoomId(type);

            // Step 3: Ensure uniqueness (extra safety)
            while (allocatedRoomIds.contains(roomId)) {
                roomId = generateRoomId(type);
            }

            // Step 4: Allocate
            allocatedRoomIds.add(roomId);

            allocationMap.putIfAbsent(type, new HashSet<>());
            allocationMap.get(type).add(roomId);

            // Step 5: Update inventory immediately
            inventory.updateAvailability(type, -1);

            // Step 6: Confirm booking
            System.out.println("Booking Confirmed!");
            System.out.println("Guest: " + guest);
            System.out.println("model.Room Type: " + type);
            System.out.println("model.Room ID: " + roomId);
        }
    }

    // Generate unique room ID
    private String generateRoomId(String type) {
        return type.substring(0, 2).toUpperCase() + "-" + (roomCounter++);
    }

    // Display allocations
    public void displayAllocations() {
        System.out.println("\nFinal model.Room Allocations:");

        for (String type : allocationMap.keySet()) {
            System.out.println(type + " -> " + allocationMap.get(type));
        }
    }
}

// Main class
public class UseCase6RoomAllocationService {

    public static void main(String[] args) {

        // Inventory setup
        RoomInventory inventory = new RoomInventory();
        inventory.addRoomType("Single", 2);
        inventory.addRoomType("Double", 1);
        inventory.addRoomType("Suite", 1);

        // Queue setup
        BookingRequestQueue queue = new BookingRequestQueue();
        queue.addRequest(new Reservation("Aditi", "Single"));
        queue.addRequest(new Reservation("Rahul", "Single"));
        queue.addRequest(new Reservation("Neha", "Single")); // extra (should fail)
        queue.addRequest(new Reservation("Karan", "Suite"));

        // Booking service
        BookingService service = new BookingService(inventory);

        // Process queue
        service.processRequests(queue);

        // Final state
        service.displayAllocations();
        inventory.displayInventory();
    }
}
