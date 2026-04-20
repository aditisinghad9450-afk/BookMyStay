package usecase;

import service.RoomInventory;

class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

class InvalidBookingValidator {

    public static void validate(String roomType, RoomInventory inventory)
            throws InvalidBookingException {

        // Check null or empty
        if (roomType == null || roomType.trim().isEmpty()) {
            throw new InvalidBookingException("model.Room type cannot be empty.");
        }

        // Check valid room type
        if (inventory.getAvailability(roomType) == 0
                && !inventoryHasType(roomType, inventory)) {
            throw new InvalidBookingException("Invalid room type: " + roomType);
        }

        // Check availability
        if (inventory.getAvailability(roomType) <= 0) {
            throw new InvalidBookingException("No rooms available for: " + roomType);
        }
    }

    // Helper method to check existence
    private static boolean inventoryHasType(String roomType, RoomInventory inventory) {
        return inventory.getAvailability(roomType) > 0
                || inventory.getAvailability(roomType) == 0;
    }
}

// Main class
public class UseCase9ErrorHandlingValidation {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        inventory.addRoomType("Single", 1);
        inventory.addRoomType("Double", 0);

        // Test cases
        String[] testInputs = {"Single", "Double", "Suite", "", null};

        for (String input : testInputs) {

            System.out.println("\nTrying to book: " + input);

            try {
                InvalidBookingValidator.validate(input, inventory);

                // If valid → proceed
                inventory.bookRoom(input);
                System.out.println("Booking successful for " + input);

            } catch (InvalidBookingException e) {

                System.out.println("Booking failed: " + e.getMessage());
            } catch (Exception e) {

                System.out.println("Unexpected error occurred.");
            }
        }

        // Final state
        inventory.displayInventory();
    }
}