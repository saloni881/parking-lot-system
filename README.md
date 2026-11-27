# 🚗 Parking Lot Management System

A simple **console-based Java application** that manages a parking lot. It can park vehicles, issue tickets, calculate parking charges, and generate reports. All data is stored in a **MySQL database** using **JDBC**.

I built this project to practice **Object-Oriented Programming (OOP)** and **Design Patterns** in a real-life style problem.

---

## ✨ Features

- Park a vehicle (Car, Bike, or Truck) in a free slot
- Generate a parking **ticket** with entry time
- Unpark a vehicle and calculate the **parking fee** automatically
- Different pricing for different vehicle types
- Multiple parking levels with slots
- Daily report and slot report
- Data saved permanently in a MySQL database

---

## 🛠️ Tech Stack

| Technology | Use |
|------------|-----|
| Java | Main programming language |
| MySQL | Database to store slots, vehicles, and tickets |
| JDBC | Connects Java with MySQL |
| Maven | Build tool and dependency management |

---

## 🧠 Concepts and Design Patterns Used

- **OOP:** Inheritance, Abstraction, Encapsulation, Polymorphism
- **Singleton Pattern:** One single database connection (`DBConnection`)
- **Factory Pattern:** Creates the right vehicle object (`VehicleFactory`)
- **Strategy Pattern:** Different pricing rules for each vehicle (`PricingStrategy`)
- **DAO Pattern:** Keeps database code separate from business logic

---

## 📁 Project Structure

```
src/main/java
│
├── core        → ParkingLot.java (main logic of the parking lot)
├── dao         → SlotDAO, TicketDAO, VehicleDAO (database operations)
├── db          → DBConnection (database connection)
├── factory     → VehicleFactory (creates Car, Bike, Truck)
├── main        → Main.java (entry point of the program)
├── model       → Vehicle, Car, Bike, Truck, VehicleType,
│                 ParkingLevel, ParkingSlot, Ticket
├── report      → Reportable, DailyReport, SlotReport
└── strategy    → PricingStrategy, CarPricing, BikePricing, TruckPricing
```

---

## 🚀 How to Run

### 1. Requirements
- Java JDK 8 or higher
- Maven
- MySQL installed and running

### 2. Clone the project
```bash
git clone https://github.com/saloni881/parking-lot-system.git
cd parking-lot-system
```

### 3. Create the database
Open MySQL and create a database:
```sql
CREATE DATABASE parking_lot;
```
Then create the tables (slots, vehicles, tickets, and levels) using the SQL script of the project.

### 4. Update database details
Open `DBConnection.java` and change these values to match your MySQL:
```java
String url = "jdbc:mysql://localhost:3306/parking_lot";
String user = "root";
String password = "02062005";
```

### 5. Build and run
```bash
mvn clean install
mvn exec:java -Dexec.mainClass="main.Main"
```

---

## 🧭 How It Works (Simple Flow)

1. User chooses an option from the menu (Park / Unpark / Report).
2. For parking, the program takes the vehicle type and number.
3. `VehicleFactory` creates the correct vehicle object.
4. `ParkingLot` finds a free slot and saves a ticket in the database.
5. While unparking, the program checks the entry time and uses the correct `PricingStrategy` to calculate the fee.
6. The slot becomes free again and reports are updated.

---

## 🔮 Future Improvements

- Add a GUI or web interface (React + Spring Boot)
- Add online payment support
- Add user login for admin and staff
- Add unit tests

---

## 👩‍💻 Author

**Saloni Agrawal**
B.Tech (Cyber Security), Bhopal
GitHub: [saloni881 ](https://github.com/saloni881/parking-lot-system)

---