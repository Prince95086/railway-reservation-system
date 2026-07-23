package main;

import train.Train;
import train.TrainService;

import java.util.Scanner;

public class TrainModule {
    private static Scanner scanner = new Scanner(System.in);

    public static void trainMenu(TrainService trainService) {
        while (true) {
            System.out.println("\n--- TRAIN MODULE ---");
            System.out.println("1. Add Train");
            System.out.println("2. Remove Train");
            System.out.println("3. Update Train");
            System.out.println("4. View All Trains");
            System.out.println("5. Search Train by Number");
            System.out.println("6. Search Trains by Route");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addTrain(trainService);
                    break;
                case 2:
                    removeTrain(trainService);
                    break;
                case 3:
                    updateTrain(trainService);
                    break;
                case 4:
                    trainService.viewAllTrains();
                    break;
                case 5:
                    searchTrain(trainService);
                    break;
                case 6:
                    searchTrainsByRoute(trainService);
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addTrain(TrainService trainService) {
        System.out.print("Enter train number: ");
        String trainNumber = scanner.nextLine();
        System.out.print("Enter train name: ");
        String trainName = scanner.nextLine();
        System.out.print("Enter source station: ");
        String source = scanner.nextLine();
        System.out.print("Enter destination station: ");
        String destination = scanner.nextLine();
        System.out.print("Enter total seats: ");
        int totalSeats = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter fare: ");
        double fare = scanner.nextDouble();
        scanner.nextLine();

        Train train = new Train(trainNumber, trainName, source, destination, totalSeats, fare);
        if (trainService.addTrain(train)) {
            System.out.println("Train added successfully!");
        } else {
            System.out.println("Failed to add train! Train number may already exist.");
        }
    }

    private static void removeTrain(TrainService trainService) {
        System.out.print("Enter train number to remove: ");
        String trainNumber = scanner.nextLine();
        if (trainService.removeTrain(trainNumber)) {
            System.out.println("Train removed successfully!");
        } else {
            System.out.println("Train not found!");
        }
    }

    private static void updateTrain(TrainService trainService) {
        System.out.print("Enter train number to update: ");
        String trainNumber = scanner.nextLine();
        
        Train train = trainService.getTrainByNumber(trainNumber);
        if (train == null) {
            System.out.println("Train not found!");
            return;
        }

        System.out.println("Current details: " + train);
        System.out.println("\nUpdate options (press Enter to keep current value):");
        System.out.print("New train name: ");
        String trainName = scanner.nextLine();
        if (!trainName.isEmpty()) train.setTrainName(trainName);
        
        System.out.print("New source: ");
        String source = scanner.nextLine();
        if (!source.isEmpty()) train.setSource(source);
        
        System.out.print("New destination: ");
        String destination = scanner.nextLine();
        if (!destination.isEmpty()) train.setDestination(destination);
        
        System.out.print("New total seats (0 to keep current): ");
        int seats = scanner.nextInt();
        scanner.nextLine();
        if (seats > 0) train.setTotalSeats(seats);
        
        System.out.print("New fare (0 to keep current): ");
        double fare = scanner.nextDouble();
        scanner.nextLine();
        if (fare > 0) train.setFare(fare);

        if (trainService.updateTrain(train)) {
            System.out.println("Train updated successfully!");
        } else {
            System.out.println("Failed to update train!");
        }
    }

    private static void searchTrain(TrainService trainService) {
        System.out.print("Enter train number: ");
        String trainNumber = scanner.nextLine();
        Train train = trainService.getTrainByNumber(trainNumber);
        if (train != null) {
            System.out.println("Train found: " + train);
        } else {
            System.out.println("Train not found!");
        }
    }

    private static void searchTrainsByRoute(TrainService trainService) {
        System.out.print("Enter source station: ");
        String source = scanner.nextLine();
        System.out.print("Enter destination station: ");
        String destination = scanner.nextLine();
        
        var trains = trainService.searchTrainsByRoute(source, destination);
        if (trains.isEmpty()) {
            System.out.println("No trains found for this route.");
        } else {
            System.out.println("\n--- TRAINS FOUND ---");
            for (Train train : trains) {
                System.out.println(train);
            }
        }
    }
}