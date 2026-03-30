#  Smart Traffic Fine Management System

A Java-based console application that simulates how traffic police departments manage violations, issue fines, and track payments. Built as a capstone project demonstrating core Object-Oriented Programming concepts in Java.

---

## 📌 Table of Contents
- [About the Project](#about-the-project)
- [Features](#features)
- [OOP Concepts Used](#oop-concepts-used)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [How to Run](#how-to-run)
- [Default Login Credentials](#default-login-credentials)
- [How to Use](#how-to-use)
- [Violation Types & Fines](#violation-types--fines)
- [Technologies Used](#technologies-used)
- [Author](#author)

---

## About the Project

Traffic violation management is a real civic problem in India. Officers manually record violations, fines go untracked, and vehicle owners have no easy way to check or pay their dues. This project solves that by providing a role-based system where:

- **Admins** manage officers and generate reports
- **Officers** register vehicles and log violations
- **Vehicle Owners** view and pay their fines

All data is saved to `.txt` files so records persist between sessions.

---

## Features

| Feature | Description |
|---|---|
|  Role-based Login | Separate portals for Admin, Officer, and Vehicle Owner |
|  Vehicle Registration | Register vehicles with owner details |
|  Log Violations | Officers can record traffic violations against vehicles |
|  Auto Fine Calculation | Fine amount is automatically calculated based on violation type |
|  Search Vehicle | Search any vehicle by number and view its violation history |
|  Pay Fine | Vehicle owners can pay fines and get receipts |
|  Generate Report | Admin can generate full summary reports saved to file |
|  Data Persistence | All data saved to `.txt` files — no data lost on restart |

---

##  OOP Concepts Used

| Concept | How it is Used |
|---|---|
| **Abstraction** | `Person` is an abstract class with abstract method `getRole()` |
| **Inheritance** | `Admin`, `Officer`, `VehicleOwner` all extend `Person` |
| **Encapsulation** | All class fields are private with public getters |
| **Polymorphism** | `getRole()` method overridden differently in each subclass |
| **File I/O** | `FileHandler` saves and loads all data to `.txt` files |

---

## Project Structure

```
TrafficFineSystem/
├── src/
│   ├── Main.java              → Entry point, main menu
│   ├── Person.java            → Abstract parent class
│   ├── Admin.java             → Admin subclass
│   ├── Officer.java           → Officer subclass
│   ├── VehicleOwner.java      → Vehicle Owner subclass
│   ├── Vehicle.java           → Vehicle entity
│   ├── Violation.java         → Violation entity
│   ├── FineCalculator.java    → Fine calculation logic
│   ├── DataStore.java         → Central in-memory data store
│   ├── FileHandler.java       → Save & load data to files
│   ├── ReportGenerator.java   → Generate violation reports
│   ├── AdminMenu.java         → Admin operations menu
│   ├── OfficerMenu.java       → Officer operations menu
│   └── OwnerMenu.java         → Vehicle owner portal menu
├── data/                      → Auto-created folder for saved data
│   ├── vehicles.txt
│   ├── violations.txt
│   ├── officers.txt
│   └── owners.txt
└── run.bat                    → Double-click to compile and run
```

---

##  Prerequisites

- Java JDK 17 or later
- Windows OS (for `run.bat`)
- VS Code or any Java IDE (optional)


---

## ▶️ How to Run

### Option 1 — Double Click (Easiest)
Just double-click the `run.bat` file in the project folder.

### Option 2 — Command Prompt
```cmd
cd "C:\path\to\TrafficFineSystem\src"

javac Main.java Person.java Admin.java Officer.java VehicleOwner.java Vehicle.java Violation.java FineCalculator.java DataStore.java FileHandler.java ReportGenerator.java AdminMenu.java OfficerMenu.java OwnerMenu.java

java Main
```

### Option 3 — VS Code
1. Open the `TrafficFineSystem` folder in VS Code
2. Open terminal (`Ctrl + backtick`)
3. Run the commands from Option 2 above

---

##  Default Login Credentials

| Role | Username | Password |
|---|---|---|
| Admin | `admin` | `admin123` |
| Officer | Created by Admin | Set by Admin |
| Vehicle Owner | Self registered | Self created |

---

##  How to Use

### As Admin
1. Login with `admin / admin123`
2. Add a new Officer (give them username & password)
3. View all vehicles, violations, and generate reports

### As Officer
1. Login with credentials created by Admin
2. Register a vehicle (enter vehicle number, owner details)
3. Log a violation against a vehicle number
4. Search any vehicle to see its history

### As Vehicle Owner
1. Select "Vehicle Owner Portal"
2. Register yourself (your vehicle must be registered by an officer first)
3. Login → view your violations → pay fines → get receipt

---

##  Violation Types & Fines

| Violation | Fine Amount |
|---|---|
| Signal Jump | Rs. 1,000 |
| Speeding | Rs. 2,000 |
| No Helmet | Rs. 500 |
| No Seatbelt | Rs. 500 |
| Wrong Parking | Rs. 300 |
| Drunk Driving | Rs. 10,000 |
| No License | Rs. 5,000 |
| Wrong Lane | Rs. 1,500 |
| Mobile Usage | Rs. 1,000 |

---

## 👨‍💻 Author

**ANUKRITI AGRAWAL**
- GitHub: [anukriti-30](https://github.com/anukriti-30)
- Email: anukriti30@email.com

--- 

## 📄 License

This project is submitted as part of a Java Programming Capstone (BYOP).