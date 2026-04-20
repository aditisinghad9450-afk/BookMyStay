package usecase;

import service.RoomInventory;

import java.util.*;
class SearchService {

    public void searchAvailableRooms(RoomInventory inventory, List<Room> rooms) {

        System.out.println("\nAvailable Rooms:\n");

        for (Room Room : rooms) {

            String type = Room.getType();
            int available = inventory.getAvailability(type);


            if (available > 0) {
                System.out.println("model.Room Type: " + type);
                System.out.println("Price: ₹" + Room.getPrice());
                System.out.println("Amenities: " + Room.getAmenities());
                System.out.println("Available: " + available);
                System.out.println("-------------------------");
            }
        }
    }
}

// Main class
public class UseCase4RoomSearch {

    public static void main(String[] args) {

        // Step 1: Setup inventory
        RoomInventory inventory = new RoomInventory();
        inventory.addRoomType("Single", 2);
        inventory.addRoomType("Double", 0);
        inventory.addRoomType("Suite", 1);

        // Step 2: Setup room details (Domain model)
        List<Room> rooms = new ArrayList<>();

        rooms.add(new Room("Single", 2000, "AC, WiFi"));
        rooms.add(new Room("Double", 3500, "AC, WiFi, TV"));
        rooms.add(new Room("Suite", 6000, "AC, WiFi, TV, Mini Bar"));

        // Step 3: Search (READ ONLY)
        SearchService searchService = new SearchService();
        searchService.searchAvailableRooms(inventory, rooms);
    }
}