package reservation;

public class Ticket {
    private String ticketId;
    private String username;
    private String trainNumber;
    private String passengerName;
    private String date;
    private int numberOfSeats;
    private double totalFare;
    private String status; // CONFIRMED, CANCELLED

    public Ticket(String ticketId, String username, String trainNumber, String passengerName, 
                  String date, int numberOfSeats, double totalFare) {
        this.ticketId = ticketId;
        this.username = username;
        this.trainNumber = trainNumber;
        this.passengerName = passengerName;
        this.date = date;
        this.numberOfSeats = numberOfSeats;
        this.totalFare = totalFare;
        this.status = "CONFIRMED";
    }

    public String getTicketId() { return ticketId; }
    public void setTicketId(String ticketId) { this.ticketId = ticketId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getTrainNumber() { return trainNumber; }
    public void setTrainNumber(String trainNumber) { this.trainNumber = trainNumber; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }
    public double getTotalFare() { return totalFare; }
    public void setTotalFare(double totalFare) { this.totalFare = totalFare; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId='" + ticketId + '\'' +
                ", username='" + username + '\'' +
                ", trainNumber='" + trainNumber + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", date='" + date + '\'' +
                ", numberOfSeats=" + numberOfSeats +
                ", totalFare=" + totalFare +
                ", status='" + status + '\'' +
                '}';
    }
}