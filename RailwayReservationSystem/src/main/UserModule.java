package main;

import reservation.BookingService;
import user.UserService;

import java.util.Scanner;

public class UserModule {
    private static Scanner scanner = new Scanner(System.in);

    public static void userLogin(UserService userService, BookingService bookingService) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (userService.authenticateUser(username, password)) {
            System.out.println("Login successful! Welcome " + username);
            userMenu(username, userService, bookingService);
        } else {
            System.out.println("Invalid credentials! Please try again.");
        }
    }

    public static void registerUser(UserService userService) {
        System.out.print("Enter new username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        if (userService.registerUser(username, password, fullName, email, phone)) {
            System.out.println("Registration successful! Please login.");
        } else {
            System.out.println("Registration failed! Username may already exist.");
        }
    }

    private static void userMenu(String username, UserService userService, BookingService bookingService) {
        while (true) {
            System.out.println("\n--- USER MODULE ---");
            System.out.println("1. Search Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. View Booking History");
            System.out.println("5. View All Trains");
            System.out.println("6. Logout");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    bookingService.searchTrains();
                    break;
                case 2:
                    bookingService.bookTicket(username);
                    break;
                case 3:
                    bookingService.cancelTicket(username);
                    break;
                case 4:
                    bookingService.viewBookingHistory(username);
                    break;
                case 5:
                    bookingService.viewAllTrains();
                    break;
                case 6:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}