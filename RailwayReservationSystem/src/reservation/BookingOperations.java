package reservation;

import train.Train;

import java.util.*;

public class BookingOperations {
    private BookingService bookingService;

    public BookingOperations() {
        this.bookingService = new BookingService();
    }

    public void processBooking(String username) {
        bookingService.bookTicket(username);
    }

    public void processCancellation(String username) {
        bookingService.cancelTicket(username);
    }

    public void showBookingHistory(String username) {
        bookingService.viewBookingHistory(username);
    }

    public void searchAvailableTrains() {
        bookingService.searchTrains();
    }

    public void displayAllTrains() {
        bookingService.viewAllTrains();
    }

    public List<Ticket> getAllBookings() {
        return bookingService.getAllTickets();
    }
}