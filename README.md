# 🚌 Bus Reservation System

A simple **Bus Reservation System** built using **Java, JDBC, and a Frontend with HTML, CSS, and JavaScript**.  
The project simulates bus bookings, manages capacity, and demonstrates database connectivity using MySQL.

---

## ✨ Features

### Java OOP Backend
- **Bus.java**: Stores bus information (number, AC/non-AC, capacity)
- **Booking.java**: Handles passenger bookings with date validation
- **BusDemo.java**: Console-based bus booking system

### JDBC Database Demo
- **JDBCDemo.java**: Connects to MySQL database
- Demonstrates CRUD operations (read, insert, update, delete)
- Includes prepared statements, stored procedures, batch processing, commit/rollback

### Frontend Interface
- **index.html**: User interface for bus booking
- **style.css**: Styling for the booking system
- **script.js**: JavaScript logic for booking validation and capacity management

---

## 📂 Project Structure


BusReservationSystem/
│
├── src/                        # Java source code
│   ├── busResv/                # Package for bus reservation logic
│   │   ├── Bus.java            # Bus class (bus info)
│   │   ├── Booking.java        # Booking class (passenger booking + validation)
│   │   └── BusDemo.java        # Console-based booking demo
│   │
│   └── JDBCDemo.java           # JDBC demo for MySQL connectivity
│
├── frontend/                   # Frontend files
│   ├── index.html              # Booking interface
│   ├── style.css               # Styling for UI
│   └── script.js               # Booking logic in JavaScript
│
├── database/                   # Database scripts
│   └── bus_reservation.sql     # SQL schema and sample data
│
├── README.md                   # Documentation
└── .gitignore                  # Git ignore file (optional)

