package main;

import admin.AdminService;
import reservation.BookingService;
import reservation.Ticket;

import java.util.List;
import java.util.Scanner;

public class ReservationModule {
    private static Scanner scanner = new Scanner(System.in);
    private static BookingService bookingService = new BookingService();

    public static void reservationMenu(AdminService adminService) {
        while (true) {
            System.out.println("\n--- RESERVATION MODULE ---");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Search Trains");
            System.out.println("4. View All Bookings");
            System.out.println("5. View Booking by Ticket ID");
            System.out.println("6. View Bookings by Train");
            System.out.println("7. View Bookings by User");
            System.out.println("8. View Booking Statistics");
            System.out.println("9. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    bookTicket();
                    break;
                case 2:
                    cancelTicket();
                    break;
                case 3:
                    bookingService.searchTrains();
                    break;
                case 4:
                    viewAllBookings(adminService);
                    break;
                case 5:
                    viewBookingByTicketId(adminService);
                    break;
                case 6:
                    viewBookingsByTrain(adminService);
                    break;
                case 7:
                    viewBookingsByUser(adminService);
                    break;
                case 8:
                    viewBookingStatistics(adminService);
                    break;
                case 9:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void bookTicket() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        bookingService.bookTicket(username);
    }

    private static void cancelTicket() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        bookingService.cancelTicket(username);
    }

    private static void viewAllBookings(AdminService adminService) {
        List<Ticket> tickets = adminService.getAllTickets();
        if (tickets.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        System.out.println("\n--- ALL BOOKINGS ---");
        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
        System.out.println("Total Bookings: " + tickets.size());
    }

    private static void viewBookingByTicketId(AdminService adminService) {
        System.out.print("Enter ticket ID: ");
        String ticketId = scanner.nextLine();
        
        Ticket ticket = adminService.getTicketById(ticketId);
        if (ticket != null) {
            System.out.println("Booking found: " + ticket);
        } else {
            System.out.println("Ticket not found!");
        }
    }

    private static void viewBookingsByTrain(AdminService adminService) {
        System.out.print("Enter train number: ");
        String trainNumber = scanner.nextLine();
        
        List<Ticket> tickets = adminService.getTicketsByTrain(trainNumber);
        if (tickets.isEmpty()) {
            System.out.println("No bookings found for this train.");
            return;
        }
        System.out.println("\n--- BOOKINGS FOR TRAIN " + trainNumber + " ---");
        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
        System.out.println("Total Bookings: " + tickets.size());
    }

    private static void viewBookingsByUser(AdminService adminService) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        
        List<Ticket> tickets = adminService.getTicketsByUser(username);
        if (tickets.isEmpty()) {
            System.out.println("No bookings found for this user.");
            return;
        }
        System.out.println("\n--- BOOKINGS FOR USER " + username + " ---");
        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
        System.out.println("Total Bookings: " + tickets.size());
    }

    private static void viewBookingStatistics(AdminService adminService) {
        List<Ticket> tickets = adminService.getAllTickets();
        if (tickets.isEmpty()) {
            System.out.println("No booking data available.");
            return;
        }

        double totalRevenue = 0;
        int totalSeatsBooked = 0;
        int confirmedBookings = 0;
        int cancelledBookings = 0;
        
        for (Ticket ticket : tickets) {
            totalRevenue += ticket.getTotalFare();
            totalSeatsBooked += ticket.getNumberOfSeats();
            if (ticket.getStatus().equals("CONFIRMED")) {
                confirmedBookings++;
            } else {
                cancelledBookings++;
            }
        }

        System.out.println("\n--- BOOKING STATISTICS ---");
        System.out.println("Total Bookings: " + tickets.size());
        System.out.println("Confirmed Bookings: " + confirmedBookings);
        System.out.println("Cancelled Bookings: " + cancelledBookings);
        System.out.println("Total Seats Booked: " + totalSeatsBooked);
        System.out.println("Total Revenue: $" + totalRevenue);
        System.out.println("Average Revenue per Booking: $" + (totalRevenue / tickets.size()));
    }
}