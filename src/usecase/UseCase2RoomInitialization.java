package usecase;

/**
 * usecase.UseCase2RoomInitialization
 *
 * Demonstrates initialization of room types and static availability.
 *
 * @author Aditi
 * @version 2.1
 */

public class UseCase2RoomInitialization {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" Hotel Booking System - Version 2.1");
        System.out.println(" model.Room Availability");
        System.out.println("======================================");

        // Create room objects
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Static availability variables
        int singleAvailable = 5;
        int doubleAvailable = 3;
        int suiteAvailable = 2;

        // Display room details
        System.out.println("\n" + single.getRoomType());
        single.displayRoomDetails();
        System.out.println("Available Rooms: " + singleAvailable);

        System.out.println("\n" + doubleRoom.getRoomType());
        doubleRoom.displayRoomDetails();
        System.out.println("Available Rooms: " + doubleAvailable);

        System.out.println("\n" + suite.getRoomType());
        suite.displayRoomDetails();
        System.out.println("Available Rooms: " + suiteAvailable);

        System.out.println("\nApplication finished.");
    }
}