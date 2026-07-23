package reservation;

import train.Train;
import train.TrainService;
import user.UserService;

import java.io.*;
import java.util.*;

public class BookingService {
    private TrainService trainService;
    private UserService userService;
    private List<Ticket> tickets = new ArrayList<>();
    private int ticketCounter = 1000;
    
    // Dynamic path - works from any directory
    private static final String DATA_DIR = getDataDirectory();
    private static final String TICKET_FILE = DATA_DIR + "tickets.txt";

    private static String getDataDirectory() {
        // Try different possible paths
        String[] possiblePaths = {
            "src/data/",           // When running from project root
            "data/",               // When running from src directory
            "../src/data/",        // When running from some subdirectory
            System.getProperty("user.dir") + "/src/data/",  // Absolute path
            System.getProperty("user.dir") + "/data/"       // Absolute path from src
        };
        
        for (String path : possiblePaths) {
            File dir = new File(path);
            if (dir.exists() || dir.mkdirs()) {
                // Try to create a test file to verify write access
                try {
                    File testFile = new File(path + "test.txt");
                    testFile.createNewFile();
                    testFile.delete();
                    System.out.println("Using data directory: " + path);
                    return path;
                } catch (IOException e) {
                    // Continue to next path
                }
            }
        }
        
        // Default fallback - will create in current directory
        System.out.println("Using fallback data directory: data/");
        return "data/";
    }

    public BookingService() {
        trainService = new TrainService();
        userService = new UserService();
        ensureDataDirectory();
        loadTickets();
    }

    private void ensureDataDirectory() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public void searchTrains() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter source station: ");
        String source = scanner.nextLine();
        System.out.print("Enter destination station: ");
        String destination = scanner.nextLine();

        List<Train> availableTrains = trainService.searchTrainsByRoute(source, destination);
        
        if (availableTrains.isEmpty()) {
            System.out.println("No trains found for the given route.");
        } else {
            System.out.println("\n--- AVAILABLE TRAINS ---");
            for (Train train : availableTrains) {
                System.out.println(train);
            }
        }
    }

    public void viewAllTrains() {
        trainService.viewAllTrains();
    }

    public void bookTicket(String username) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter train number: ");
        String trainNumber = scanner.nextLine();
        
        Train selectedTrain = trainService.getTrainByNumber(trainNumber);
        if (selectedTrain == null) {
            System.out.println("Train not found!");
            return;
        }

        if (selectedTrain.getAvailableSeats() == 0) {
            System.out.println("No seats available on this train!");
            return;
        }

        System.out.print("Enter number of seats to book: ");
        int seats = scanner.nextInt();
        scanner.nextLine();

        if (seats > selectedTrain.getAvailableSeats()) {
            System.out.println("Not enough seats available! Available seats: " + selectedTrain.getAvailableSeats());
            return;
        }

        System.out.print("Enter passenger name: ");
        String passengerName = scanner.nextLine();
        System.out.print("Enter travel date (DD-MM-YYYY): ");
        String date = scanner.nextLine();

        // Generate ticket ID
        String ticketId = "TKT" + (ticketCounter++);
        double totalFare = seats * selectedTrain.getFare();

        // Book seats
        selectedTrain.setAvailableSeats(selectedTrain.getAvailableSeats() - seats);

        Ticket ticket = new Ticket(ticketId, username, trainNumber, passengerName, date, seats, totalFare);
        tickets.add(ticket);
        saveTickets();

        System.out.println("\n--- TICKET BOOKED SUCCESSFULLY ---");
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Train: " + selectedTrain.getTrainName());
        System.out.println("Route: " + selectedTrain.getSource() + " to " + selectedTrain.getDestination());
        System.out.println("Passenger: " + passengerName);
        System.out.println("Number of Seats: " + seats);
        System.out.println("Total Fare: $" + totalFare);
        System.out.println("Date: " + date);
        System.out.println("Status: CONFIRMED");
    }

    public void cancelTicket(String username) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter ticket ID to cancel: ");
        String ticketId = scanner.nextLine();

        Ticket ticketToCancel = null;
        for (Ticket ticket : tickets) {
            if (ticket.getTicketId().equals(ticketId) && ticket.getUsername().equals(username)) {
                ticketToCancel = ticket;
                break;
            }
        }

        if (ticketToCancel == null) {
            System.out.println("Ticket not found or you don't have permission to cancel this ticket!");
            return;
        }

        if (ticketToCancel.getStatus().equals("CANCELLED")) {
            System.out.println("This ticket has already been cancelled!");
            return;
        }

        // Restore seats
        Train train = trainService.getTrainByNumber(ticketToCancel.getTrainNumber());
        if (train != null) {
            train.setAvailableSeats(train.getAvailableSeats() + ticketToCancel.getNumberOfSeats());
        }

        ticketToCancel.setStatus("CANCELLED");
        saveTickets();

        System.out.println("Ticket " + ticketId + " cancelled successfully!");
        System.out.println("Refund Amount: $" + ticketToCancel.getTotalFare());
    }

    public void viewBookingHistory(String username) {
        List<Ticket> userTickets = new ArrayList<>();
        for (Ticket ticket : tickets) {
            if (ticket.getUsername().equals(username)) {
                userTickets.add(ticket);
            }
        }

        if (userTickets.isEmpty()) {
            System.out.println("No booking history found!");
            return;
        }

        System.out.println("\n--- BOOKING HISTORY ---");
        for (Ticket ticket : userTickets) {
            System.out.println(ticket);
        }
    }

    public List<Ticket> getAllTickets() {
        return tickets;
    }

    private void loadTickets() {
        File file = new File(TICKET_FILE);
        if (!file.exists()) {
            try {
                file.createNewFile();
                System.out.println("Created empty tickets file: " + TICKET_FILE);
            } catch (IOException e) {
                System.err.println("Error creating tickets file: " + e.getMessage());
            }
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 8) {
                    Ticket ticket = new Ticket(data[0], data[1], data[2], data[3], data[4], 
                            Integer.parseInt(data[5]), Double.parseDouble(data[6]));
                    ticket.setStatus(data[7]);
                    tickets.add(ticket);
                    count++;
                }
            }
            System.out.println("Loaded " + count + " tickets from " + TICKET_FILE);
        } catch (IOException e) {
            System.err.println("Error loading tickets: " + e.getMessage());
        }
    }

    private void saveTickets() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TICKET_FILE))) {
            for (Ticket ticket : tickets) {
                bw.write(ticket.getTicketId() + "," + ticket.getUsername() + "," +
                         ticket.getTrainNumber() + "," + ticket.getPassengerName() + "," +
                         ticket.getDate() + "," + ticket.getNumberOfSeats() + "," +
                         ticket.getTotalFare() + "," + ticket.getStatus());
                bw.newLine();
            }
            System.out.println("Saved " + tickets.size() + " tickets to " + TICKET_FILE);
        } catch (IOException e) {
            System.err.println("Error saving tickets: " + e.getMessage());
        }
    }
}