# 🚆 Railway Reservation System

A **console-based Railway Reservation System** built in **Java**, designed to simplify railway ticket booking and train management. The application allows users to search trains, book and cancel tickets, and view booking history, while administrators can manage trains, reservations, users, and booking statistics.

---

# 📌 Features

## 👤 User Module
- Register a new account
- Login securely
- Search available trains
- Book railway tickets
- Cancel booked tickets
- View booking history

---

## 👨‍💼 Admin Module
- Login with admin credentials
- Add new admin accounts
- Manage trains
  - Add train
  - Remove train
  - Update train details
  - View all trains
  - Search train by number
  - Search trains by route
- Manage reservations
- View all registered users
- Generate booking reports and statistics

---

## 🎫 Reservation Module
- Book tickets
- Cancel tickets
- View all bookings
- Search booking using Ticket ID
- View bookings by username
- View bookings by train number
- Generate reservation statistics
  - Total bookings
  - Confirmed bookings
  - Cancelled bookings
  - Total seats booked
  - Total revenue
  - Average revenue per booking

---

## 🚉 Train Module
- Add trains
- Remove trains
- Update train details
- View all trains
- Search train by number
- Search trains by source and destination

---

# 🛠️ Tech Stack

| Technology | Description |
|------------|-------------|
| **Language** | Java |
| **Storage** | Flat Text Files (.txt) |
| **Database** | No external database required |
| **Interface** | Command Line Interface (CLI) |
| **Architecture** | Modular Object-Oriented Programming |

---

# 📂 Project Structure

```text
RailwayReservationSystem/
│
├── src/
│   ├── main/
│   │   ├── Main.java
│   │   ├── UserModule.java
│   │   ├── AdminModule.java
│   │   ├── TrainModule.java
│   │   └── ReservationModule.java
│   │
│   ├── user/
│   │   ├── User.java
│   │   └── UserService.java
│   │
│   ├── admin/
│   │   ├── Admin.java
│   │   └── AdminService.java
│   │
│   ├── train/
│   │   ├── Train.java
│   │   └── TrainService.java
│   │
│   ├── reservation/
│   │   ├── Ticket.java
│   │   ├── Passenger.java
│   │   ├── BookingOperations.java
│   │   └── BookingService.java
│   │
│   ├── utils/
│   │   └── FileUtils.java
│   │
│   └── data/
│       ├── users.txt
│       ├── admins.txt
│       ├── trains.txt
│       └── tickets.txt
│
└── README.md
```

---

# ⚙️ How It Works

The application stores all data using plain text files located inside the **data/** directory.

### **Authentication**
- User registration and login
- Admin login
- User/Admin information stored in text files

### **Train Management**
- Add, update and remove trains
- Search trains by number
- Search trains using source and destination

### **Reservation System**
- Book tickets
- Cancel tickets
- Seat availability management
- Booking history
- Reservation statistics

### **Data Persistence**
The project uses a custom **FileUtils** class for reading and writing data to text files, ensuring all information persists even after restarting the application.

---

# 🚀 Getting Started

## Prerequisites

- Java JDK 8 or above
- Command Prompt / Terminal

---

## Clone Repository

```bash
git clone https://github.com/Prince95086/railway-reservation-system.git
```

---

## Navigate to Source Folder

```bash
cd railway-reservation-system/src
```

---

## Compile the Project

```bash
javac -d ../out main/*.java user/*.java admin/*.java train/*.java reservation/*.java utils/*.java
```

---

## Run the Project

```bash
java -cp ../out main.Main
```

---

# 🖥️ Application Menu

```text
========================================
  WELCOME TO RAILWAY RESERVATION SYSTEM
========================================

--------- MAIN MENU ---------

1. User Module
2. Admin Module
3. Reservation Module
4. Train Module
5. Register New User
6. Exit
```

### User Flow

```text
Register
      │
      ▼
Login
      │
      ▼
Search Train
      │
      ▼
Book Ticket
      │
      ▼
View Booking History
```

### Admin Flow

```text
Admin Login
      │
      ▼
Manage Trains
      │
      ├── Add Train
      ├── Update Train
      ├── Remove Train
      └── View Trains
      │
      ▼
Manage Reservations
      │
      ▼
View Reports & Statistics
```

---

# 📈 Booking Statistics

The system can generate useful reports including:

- Total Bookings
- Confirmed Tickets
- Cancelled Tickets
- Total Seats Booked
- Total Revenue
- Average Revenue per Booking

---

# ✨ Future Enhancements

- MySQL/PostgreSQL Database Integration
- Password Encryption using BCrypt
- Better Exception Handling
- Input Validation
- GUI using Java Swing or JavaFX
- Web-based Version using Spring Boot
- Online Payment Integration
- PNR Status Tracking
- Email/SMS Ticket Confirmation

---

# 🎯 Learning Outcomes

Through this project, I gained hands-on experience with:

- Java Object-Oriented Programming
- File Handling
- Collections Framework
- Exception Handling
- Modular Project Design
- Command Line Application Development
- CRUD Operations
- Authentication System
- Data Persistence without Database

---

# 👨‍💻 Author

**Prince Kumar**

- 🎓 Information Technology Student
- 💻 Full Stack MERN Developer
- ☕ Java Developer
- 🚀 Aspiring Software Engineer

### GitHub

**https://github.com/Prince95086**

---

# ⭐ Support

If you found this project useful, consider giving it a **⭐ Star** on GitHub.
It helps support the project and motivates future improvements.

---
