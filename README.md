# 🚗 Smart Parking System (Low Level Design)

A scalable and object-oriented **Smart Parking System** built using clean design principles.  
This project demonstrates a real-world **Low Level Design (LLD)** implementation of a multi-floor parking lot system with extensibility, maintainability, and modular structure.

---

## 📌 Project Overview

The Smart Parking System simulates how a real-world parking lot operates:

- Multiple Floors
- Multiple Parking Spot Types
- Vehicle Entry & Exit
- Ticket Generation
- Spot Allocation Strategy
- Real-time Availability Tracking

This project focuses on strong **OOP principles**, proper **class design**, and clean architecture.

---

## 🏗️ System Architecture

The system is structured around the following core components:

- **ParkingLot** → Manages entire parking structure
- **ParkingFloor** → Represents each floor
- **ParkingSpot** → Individual parking spots
- **Vehicle** → Abstract vehicle class
- **Ticket** → Generated during entry
- **Enums** → VehicleType, SpotType, TicketStatus

---

## 🚘 Supported Vehicle Types

- Bike
- Car
- Truck

Each vehicle type is assigned to compatible parking spots only.

---

## 🅿️ Supported Parking Spot Types

- Bike Spot
- Compact Spot
- Large Spot

Spot allocation is based on vehicle size compatibility.

---

## ⚙️ Features

### ✅ Multi-Floor Parking
- Supports multiple parking floors.
- Each floor maintains its own spot availability.

### ✅ Intelligent Spot Allocation
- Automatically assigns the nearest available compatible spot.
- Prevents incorrect vehicle-spot mapping.

### ✅ Ticket Generation
- Generates a ticket at entry.
- Associates ticket with:
    - Vehicle number
    - Spot number
    - Entry time

### ✅ Vehicle Exit Flow
- Frees parking spot on exit.
- Updates system availability.
- Calculates parking duration (if implemented).

### ✅ Real-Time Availability Tracking
- Shows available spots per floor.
- Shows available spots per type.

### ✅ Clean Object-Oriented Design
- Encapsulation
- Abstraction
- Inheritance
- Separation of concerns
- Extensible design for future features

---

## 🧠 Design Principles Used

- SOLID Principles
- Open/Closed Principle
- Single Responsibility Principle
- Proper Layered Structure
- Enum-based state handling
- Composition over inheritance where applicable

---

## 📂 Project Structure
````
Smart-Parking-System/
└── src/
├── app/
│   └── Main.java
│
├── model/
│   ├── Floor.java
│   ├── ParkingLot.java
│   ├── ParkingSpot.java
│   ├── ParkingTicket.java
│   ├── SpotStatus.java
│   ├── SpotType.java
│   ├── Vehicle.java
│   └── VehicleType.java
│
├── repository/
│   └── ParkingRepository.java
│
└── service/
├── FeeCalculator.java
├── ParkingService.java
└── SpotAllocator.java

---
````

## 🚀 How to Run

1. Clone the repository: git clone https://github.com/surajtapase/Smart-Parking-System.git

2. Open in IntelliJ IDEA (or any Java IDE)

3. Run the main class.

---

## 🔮 Possible Future Enhancements

- Payment Integration
- Pricing Strategy (Hourly / Dynamic)
- Reservation System
- Entry & Exit Gates
- Display Boards per Floor
- Admin Panel
- Database Integration
- REST API Layer
- Concurrency Handling

---

## 🎯 Learning Outcomes

This project demonstrates:

- Real-world system modeling
- Strong LLD skills
- Clean and scalable design
- Interview-ready architecture implementation

---

## 👨‍💻 Author

**Suraj Tapase**