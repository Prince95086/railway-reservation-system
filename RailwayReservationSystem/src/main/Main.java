package main;

import admin.AdminService;
import reservation.BookingService;
import train.TrainService;
import user.UserService;

import java.util.Scanner;

public class Main {
    private static AdminService adminService = new AdminService();
    private static BookingService bookingService = new BookingService();
    private static UserService userService = new UserService();
    private static TrainService trainService = new TrainService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  WELCOME TO RAILWAY RESERVATION SYSTEM");
        System.out.println("========================================");

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. User Module");
            System.out.println("2. Admin Module");
            System.out.println("3. Reservation Module");
            System.out.println("4. Train Module");
            System.out.println("5. Register New User");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    UserModule.userLogin(userService, bookingService);
                    break;
                case 2:
                    AdminModule.adminLogin(adminService);
                    break;
                case 3:
                    ReservationModule.reservationMenu(adminService);
                    break;
                case 4:
                    TrainModule.trainMenu(trainService);
                    break;
                case 5:
                    UserModule.registerUser(userService);
                    break;
                case 6:
                    System.out.println("Thank you for using Railway Reservation System!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}