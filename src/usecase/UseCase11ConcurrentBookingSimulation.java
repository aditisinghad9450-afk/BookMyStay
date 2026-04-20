package usecase;

import service.RoomInventory;

// Thread-safe Booking Service
class ConcurrentBookingService {

    private RoomInventory inventory;

    public ConcurrentBookingService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    // Critical section
    public synchronized void bookRoom(String guestName, String roomType) {

        System.out.println(Thread.currentThread().getName()
                + " trying for " + guestName);

        if (inventory.getAvailability(roomType) > 0) {

            // Simulate delay (to expose race condition if unsynchronized)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            inventory.updateAvailability(roomType, -1);

            System.out.println("✅ Booking SUCCESS for "
                    + guestName + " (" + roomType + ")");
        } else {
            System.out.println("❌ Booking FAILED for "
                    + guestName + " (" + roomType + ")");
        }
    }
}

// Thread class (Guest simulation)
class BookingThread extends Thread {

    private ConcurrentBookingService service;
    private String guestName;
    private String roomType;

    public BookingThread(ConcurrentBookingService service,
                         String guestName,
                         String roomType) {
        this.service = service;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    @Override
    public void run() {
        service.bookRoom(guestName, roomType);
    }
}

// Main class
public class UseCase11ConcurrentBookingSimulation {

    public static void main(String[] args) {

        // Inventory setup (ONLY 1 room)
        RoomInventory inventory = new RoomInventory();
        inventory.addRoomType("Single", 1);

        ConcurrentBookingService service =
                new ConcurrentBookingService(inventory);

        // Multiple users trying simultaneously
        Thread t1 = new BookingThread(service, "Aditi", "Single");
        Thread t2 = new BookingThread(service, "Rahul", "Single");
        Thread t3 = new BookingThread(service, "Neha", "Single");

        // Start threads
        t1.start();
        t2.start();
        t3.start();

        // Wait for all threads to finish
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Final inventory
        System.out.println("\nFinal Inventory:");
        inventory.displayInventory();
    }
}