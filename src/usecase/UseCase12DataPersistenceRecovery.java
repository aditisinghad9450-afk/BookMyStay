import java.io.*;
import java.util.*;
// Wrapper class for saving system state
class SystemState implements Serializable {
    RoomInventory inventory;
    List<Reservation> bookings;

    public SystemState(RoomInventory inventory, List<Reservation> bookings) {
        this.inventory = inventory;
        this.bookings = bookings;
    }
}

// Persistence Service
class PersistenceService {

    private static final String FILE_NAME = "system_state.dat";

    // Save state
    public void save(SystemState state) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            out.writeObject(state);
            System.out.println("✅ System state saved successfully.");

        } catch (IOException e) {
            System.out.println("❌ Error saving data.");
        }
    }

    // Load state
    public SystemState load() {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            SystemState state = (SystemState) in.readObject();
            System.out.println("✅ System state loaded successfully.");
            return state;

        } catch (FileNotFoundException e) {
            System.out.println("⚠ No saved data found. Starting fresh.");
        } catch (Exception e) {
            System.out.println("❌ Corrupted data. Starting fresh.");
        }

        return null;
    }
}

// Main class
public class UseCase12DataPersistenceRecovery {

    public static void main(String[] args) {

        PersistenceService service = new PersistenceService();

        // Try loading previous state
        SystemState state = service.load();

        RoomInventory inventory;
        List<Reservation> bookings;

        if (state != null) {
            inventory = state.inventory;
            bookings = state.bookings;
        } else {
            // Fresh start
            inventory = new RoomInventory();
            bookings = new ArrayList<>();

            inventory.addRoomType("Single", 2);
            inventory.addRoomType("Double", 1);
        }

        // Simulate booking
        System.out.println("\nBooking a room...");
        if (inventory.getAvailability("Single") > 0) {
            inventory.updateAvailability("Single", -1);
            bookings.add(new Reservation("Aditi", "Single"));
        }

        // Show current state
        inventory.displayInventory();

        System.out.println("\nBookings:");
        for (Reservation r : bookings) {
            System.out.println(r.getGuestName() + " -> " + r.getRoomType());
        }

        // Save before shutdown
        service.save(new SystemState(inventory, bookings));
    }
}