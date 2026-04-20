package usecase;

import util.BookingRequestQueue;

// Main class
public class UseCase5BookingRequestQueue {

    public static void main(String[] args) {

        BookingRequestQueue requestQueue = new BookingRequestQueue();

        // Step 1: Guests submit booking requests
        requestQueue.addRequest(new Reservation("Aditi", "Single"));
        requestQueue.addRequest(new Reservation("Rahul", "Double"));
        requestQueue.addRequest(new Reservation("Neha", "Suite"));

        // Step 2: Display queue (FIFO order)
        requestQueue.displayRequests();

        // Step 3: Check next request (no removal)
        Reservation next = requestQueue.peekNext();

        if (next != null) {
            System.out.println("\nNext to process: "
                    + next.getGuestName() + " -> " + next.getRoomType());
        }
    }
}