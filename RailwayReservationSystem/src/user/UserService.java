package user;

import java.io.*;
import java.util.*;

public class UserService {
    private List<User> users = new ArrayList<>();
    
    // Dynamic path - works from any directory
    private static final String DATA_DIR = getDataDirectory();
    private static final String USER_FILE = DATA_DIR + "users.txt";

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

    public UserService() {
        ensureDataDirectory();
        loadUsers();
    }

    private void ensureDataDirectory() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public boolean authenticateUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    public boolean registerUser(String username, String password, String fullName, String email, String phone) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return false;
            }
        }
        User newUser = new User(username, password, fullName, email, phone);
        users.add(newUser);
        saveUsers();
        return true;
    }

    public void viewAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        System.out.println("\n--- ALL REGISTERED USERS ---");
        for (User user : users) {
            System.out.println(user);
        }
    }

    public List<User> getAllUsers() {
        return users;
    }

    public User getUserByUsername(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    private void loadUsers() {
        File file = new File(USER_FILE);
        if (!file.exists()) {
            // Create default users
            users.add(new User("john_doe", "pass123", "John Doe", "john@email.com", "9876543210"));
            users.add(new User("jane_smith", "pass456", "Jane Smith", "jane@email.com", "8765432109"));
            users.add(new User("bob_wilson", "pass789", "Bob Wilson", "bob@email.com", "7654321098"));
            users.add(new User("alice_brown", "pass101", "Alice Brown", "alice@email.com", "6543210987"));
            users.add(new User("charlie_davis", "pass202", "Charlie Davis", "charlie@email.com", "5432109876"));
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
            System.out.println("Saved " + users.size() + " users to " + USER_FILE);
        } catch (IOException e) {
            System.err.println("Error saving users: " + e.getMessage());
        }
    }
}