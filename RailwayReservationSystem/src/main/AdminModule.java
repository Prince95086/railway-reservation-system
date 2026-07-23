package main;

import admin.AdminService;
import reservation.BookingService;
import train.TrainService;
import user.UserService;

import java.util.Scanner;

public class AdminModule {
    private static Scanner scanner = new Scanner(System.in);
    private static TrainService trainService = new TrainService();
    private static BookingService bookingService = new BookingService();

    public static void adminLogin(AdminService adminService) {
        System.out.print("Enter admin username: ");
        String username = scanner.nextLine();
        System.out.print("Enter admin password: ");
        String password = scanner.nextLine();

        if (adminService.authenticateAdmin(username, password)) {
            System.out.println("Admin login successful!");
            adminMenu(adminService);
        } else {
            System.out.println("Invalid admin credentials!");
        }
    }

    private static void adminMenu(AdminService adminService) {
        while (true) {
            System.out.println("\n--- ADMIN MODULE ---");
            System.out.println("1. Manage Trains");
            System.out.println("2. Manage Reservations");
            System.out.println("3. View All Users");
            System.out.println("4. Add New Admin");
            System.out.println("5. Logout");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    TrainModule.trainMenu(trainService);
                    break;
                case 2:
                    ReservationModule.reservationMenu(adminService);
                    break;
                case 3:
                    adminService.viewAllUsers();
                    break;
                case 4:
                    addAdmin(adminService);
                    break;
                case 5:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addAdmin(AdminService adminService) {
        System.out.print("Enter admin username: ");
        String username = scanner.nextLine();
        System.out.print("Enter admin password: ");
        String password = scanner.nextLine();
        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        if (adminService.addAdmin(username, password, fullName, email)) {
            System.out.println("Admin added successfully!");
        } else {
            System.out.println("Failed to add admin!");
        }
    }
}