# Hospital Management System 🏥

A Hospital Management System built using Java (OOP principles) with a SQL Server backend, developed as a database subject project. The system supports both a console-based interface and a GUI interface for managing hospital operations.

## 📋 Features
- Patient management (add, update, view records)
- Doctor management
- Staff management
- Room management
- Billing and cashier management
- Real-time database sync — changes made through the application directly update the SQL Server database

## 🛠️ Technologies Used
- Java (Object-Oriented Programming)
- JDBC (Java Database Connectivity)
- Microsoft SQL Server
- Java Swing (for GUI)

## 📁 Project Structure
- `DBConnection.java` – Handles the database connection
- `PatientForm.java` / `PatientManagement.java` – Patient records
- `DoctorForm.java` / `DoctorManagement.java` – Doctor records
- `StaffForm.java` / `StaffManagement.java` – Staff records
- `RoomForm.java` / `RoomManagement.java` – Room records
- `BillingForm.java` / `BillingManagement.java` – Billing records
- `CashierForm.java` / `CashierManagement.java` – Cashier operations
- `App.java` – Runs the application in **console/terminal mode**
- `MainWindow.java` – Runs the application in **GUI mode**

## ▶️ How to Run

**Console mode:**
1. Open the project in VS Code
2. Run `App.java`

**GUI mode:**
1. Open the project in VS Code
2. Run `MainWindow.java`

**Note:** Before running, update the database credentials in `DBConnection.java` with your own SQL Server username and password.

## 👩‍💻 Author
Noor Fatima
