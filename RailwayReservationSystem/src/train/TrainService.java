package train;

import java.io.*;
import java.util.*;

public class TrainService {
    private List<Train> trains = new ArrayList<>();
    
    // Dynamic path - works from any directory
    private static final String DATA_DIR = getDataDirectory();
    private static final String TRAIN_FILE = DATA_DIR + "trains.txt";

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

    public TrainService() {
        ensureDataDirectory();
        loadTrains();
    }

    private void ensureDataDirectory() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public boolean addTrain(Train train) {
        for (Train t : trains) {
            if (t.getTrainNumber().equals(train.getTrainNumber())) {
                return false;
            }
        }
        trains.add(train);
        saveTrains();
        return true;
    }

    public boolean removeTrain(String trainNumber) {
        Iterator<Train> iterator = trains.iterator();
        while (iterator.hasNext()) {
            Train train = iterator.next();
            if (train.getTrainNumber().equals(trainNumber)) {
                iterator.remove();
                saveTrains();
                return true;
            }
        }
        return false;
    }

    public boolean updateTrain(Train updatedTrain) {
        for (int i = 0; i < trains.size(); i++) {
            if (trains.get(i).getTrainNumber().equals(updatedTrain.getTrainNumber())) {
                trains.set(i, updatedTrain);
                saveTrains();
                return true;
            }
        }
        return false;
    }

    public Train getTrainByNumber(String trainNumber) {
        for (Train train : trains) {
            if (train.getTrainNumber().equals(trainNumber)) {
                return train;
            }
        }
        return null;
    }

    public void viewAllTrains() {
        if (trains.isEmpty()) {
            System.out.println("No trains available.");
            return;
        }
        System.out.println("\n--- ALL TRAINS ---");
        for (Train train : trains) {
            System.out.println(train);
        }
    }

    public List<Train> getAllTrains() {
        return trains;
    }

    public List<Train> searchTrainsByRoute(String source, String destination) {
        List<Train> result = new ArrayList<>();
        for (Train train : trains) {
            if (train.getSource().equalsIgnoreCase(source) && 
                train.getDestination().equalsIgnoreCase(destination) &&
                train.getAvailableSeats() > 0) {
                result.add(train);
            }
        }
        return result;
    }

    private void loadTrains() {
        File file = new File(TRAIN_FILE);
        if (!file.exists()) {
            // Create default trains
            trains.add(new Train("12345", "Rajdhani Express", "Delhi", "Mumbai", 100, 500.0));
            trains.add(new Train("23456", "Shatabdi Express", "Delhi", "Chandigarh", 80, 350.0));
            trains.add(new Train("34567", "Duronto Express", "Mumbai", "Chennai", 120, 600.0));
            trains.add(new Train("45678", "Jan Shatabdi", "Kolkata", "Delhi", 150, 450.0));
            trains.add(new Train("56789", "Garib Rath", "Delhi", "Jhansi", 200, 300.0));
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
                    train.setAvailableSeats(Integer.parseInt(data[4])); // Initially all seats available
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
}