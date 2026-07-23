package admin;

import reservation.Ticket;
import train.Train;
import user.User;

import java.io.*;
import java.util.*;

public class AdminService {
    private List<Admin> admins = new ArrayList<>();
    private List<Train> trains = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();
    
    // Dynamic path - works from any directory
    private static final String DATA_DIR = getDataDirectory();
    private static final String ADMIN_FILE = DATA_DIR + "admins.txt";
    private static final String TRAIN_FILE = DATA_DIR + "trains.txt";
    private static final String USER_FILE = DATA_DIR + "users.txt";
    private static final String TICKET_FILE = DATA_DIR + "tickets.txt";

    private static String getDataDirectory() {
        String[] possiblePaths = {
            "src/data/",
            "data/",
            "../src/data/",
            System.getProperty("user.dir") + "/src/data/",
            System.getProperty("user.dir") + "/data/"
        };
        
        for (String path : possiblePaths) {
            File dir = new File(path);
            if (dir.exists() || dir.mkdirs()) {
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
        return "data/";
    }

    public AdminService() {
        ensureDataDirectory();
        loadAdmins();
        loadTrains();
        loadUsers();
        loadTickets();
    }

    private void ensureDataDirectory() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public boolean authenticateAdmin(String username, String password) {
        for (Admin admin : admins) {
            if (admin.getUsername().equals(username) && admin.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    public boolean addAdmin(String username, String password, String fullName, String email) {
        for (Admin admin : admins) {
            if (admin.getUsername().equals(username)) {
                return false;
            }
        }
        Admin newAdmin = new Admin(username, password, fullName, email);
        admins.add(newAdmin);
        saveAdmins();
        return true;
    }

    public void viewAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        System.out.println("\n--- ALL USERS ---");
        for (User user : users) {
            System.out.println(user);
        }
    }

    public List<Ticket> getAllTickets() {
        return tickets;
    }

    public Ticket getTicketById(String ticketId) {
        for (Ticket ticket : tickets) {
            if (ticket.getTicketId().equals(ticketId)) {
                return ticket;
            }
        }
        return null;
    }

    public List<Ticket> getTicketsByTrain(String trainNumber) {
        List<Ticket> result = new ArrayList<>();
        for (Ticket ticket : tickets) {
            if (ticket.getTrainNumber().equals(trainNumber)) {
                result.add(ticket);
            }
        }
        return result;
    }

    public List<Ticket> getTicketsByUser(String username) {
        List<Ticket> result = new ArrayList<>();
        for (Ticket ticket : tickets) {
            if (ticket.getUsername().equals(username)) {
                result.add(ticket);
            }
        }
        return result;
    }

    // File Operations
    private void loadAdmins() {
        File file = new File(ADMIN_FILE);
        if (!file.exists()) {
            // Create default admin if file doesn't exist
            admins.add(new Admin("admin", "admin123", "System Admin", "admin@railway.com"));
            saveAdmins();
            System.out.println("Default admin created in " + ADMIN_FILE);
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    admins.add(new Admin(data[0], data[1], data[2], data[3]));
                    count++;
                }
            }
            System.out.println("Loaded " + count + " admins from " + ADMIN_FILE);
        } catch (IOException e) {
            System.err.println("Error loading admins: " + e.getMessage());
        }
    }

    private void saveAdmins() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ADMIN_FILE))) {
            for (Admin admin : admins) {
                bw.write(admin.getUsername() + "," + admin.getPassword() + "," + 
                         admin.getFullName() + "," + admin.getEmail());
                bw.newLine();
            }
            System.out.println("Saved " + admins.size() + " admins to " + ADMIN_FILE);
        } catch (IOException e) {
            System.err.println("Error saving admins: " + e.getMessage());
        }
    }

    private void loadTrains() {
        File file = new File(TRAIN_FILE);
        if (!file.exists()) {
            // Create default trains
            trains.add(new Train("12345", "Rajdhani Express", "Delhi", "Mumbai", 100, 500.0));
            trains.add(new Train("23456", "Shatabdi Express", "Delhi", "Chandigarh", 80, 350.0));
            trains.add(new Train("34567", "Duronto Express", "Mumbai", "Chennai", 120, 600.0));
            saveTrains();
            System.out.println("Default trains created in " + TRAIN_FILE);
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 6) {
                    Train train = new Train(data[0], data[1], data[2], data[3], 
                            Integer.parseInt(data[4]), Double.parseDouble(data[5]));
                    trains.add(train);
                    count++;
                }
            }
            System.out.println("Loaded " + count + " trains from " + TRAIN_FILE);
        } catch (IOException e) {
            System.err.println("Error loading trains: " + e.getMessage());
        }
    }

    private void saveTrains() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TRAIN_FILE))) {
            for (Train train : trains) {
                bw.write(train.getTrainNumber() + "," + train.getTrainName() + "," +
                         train.getSource() + "," + train.getDestination() + "," +
                         train.getTotalSeats() + "," + train.getFare());
                bw.newLine();
            }
            System.out.println("Saved " + trains.size() + " trains to " + TRAIN_FILE);
        } catch (IOException e) {
            System.err.println("Error saving trains: " + e.getMessage());
        }
    }

    private void loadUsers() {
        File file = new File(USER_FILE);
        if (!file.exists()) {
            // Create default users
            users.add(new User("john_doe", "pass123", "John Doe", "john@email.com", "9876543210"));
            users.add(new User("jane_smith", "pass456", "Jane Smith", "jane@email.com", "8765432109"));
            saveUsers();
            System.out.println("Default users created in " + USER_FILE);
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5) {
                    users.add(new User(data[0], data[1], data[2], data[3], data[4]));
                    count++;
                }
            }
            System.out.println("Loaded " + count + " users from " + USER_FILE);
        } catch (IOException e) {
            System.err.println("Error loading users: " + e.getMessage());
        }
    }

    private void saveUsers() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(USER_FILE))) {
            for (User user : users) {
                bw.write(user.getUsername() + "," + user.getPassword() + "," + 
                         user.getFullName() + "," + user.getEmail() + "," + user.getPhone());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving users: " + e.getMessage());
        }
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
            while ((line = br.readLine()) != null && !line.trim().isEmpty()) {
                String[] data = line.split(",");
                if (data.length == 7) {
                    Ticket ticket = new Ticket(data[0], data[1], data[2], data[3], 
                            data[4], Integer.parseInt(data[5]), Double.parseDouble(data[6]));
                    tickets.add(ticket);
                    count++;
                }
            }
            System.out.println("Loaded " + count + " tickets from " + TICKET_FILE);
        } catch (IOException e) {
            System.err.println("Error loading tickets: " + e.getMessage());
        }
    }
}