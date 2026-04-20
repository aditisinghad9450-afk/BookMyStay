package usecase;

import java.util.*;

// Booking History (stores confirmed reservations)
class BookingHistory {

    private List<Reservation> history;

    public BookingHistory() {
        history = new ArrayList<>();
    }

    // Add confirmed booking
    public void addBooking(Reservation reservation) {
        history.add(reservation);
        System.out.println("Booking stored for: " + reservation.getGuestName());
    }

    // Get all bookings (read-only style)
    public List<Reservation> getAllBookings() {
        return history;
    }



    // Display all bookings
    public void displayHistory() {
        System.out.println("\nBooking History:");

        if (history.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Reservation r : history) {
            System.out.println(r.getGuestName() + " -> " + r.getRoomType());
        }
    }
}

// Reporting Service
class BookingReportService {

    // Generate summary report
    public void generateSummary(List<Reservation> bookings) {

        System.out.println("\nBooking Summary Report:");

        if (bookings.isEmpty()) {
            System.out.println("No data available.");
            return;
        }

        // Count bookings per room type
        Map<String, Integer> countMap = new HashMap<>();

        for (Reservation r : bookings) {
            String type = r.getRoomType();
            countMap.put(type, countMap.getOrDefault(type, 0) + 1);
        }

        // Display report
        for (String type : countMap.keySet()) {
            System.out.println(type + " bookings: " + countMap.get(type));
        }

        // Total bookings
        System.out.println("Total bookings: " + bookings.size());
    }
}

// Main class
public class UseCase8BookingHistoryReport {

    public static void main(String[] args) {

        BookingHistory history = new BookingHistory();

        // Simulating confirmed bookings (from Use Case 6)
        history.addBooking(new Reservation("Aditi", "Single"));
        history.addBooking(new Reservation("Rahul", "Double"));
        history.addBooking(new Reservation("Neha", "Single"));
        history.addBooking(new Reservation("Karan", "Suite"));

        // Display history
        history.displayHistory();

        // Generate report
        BookingReportService reportService = new BookingReportService();
        reportService.generateSummary(history.getAllBookings());
    }
}