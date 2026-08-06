import java.sql.*;
import java.util.Scanner;

public class DoctorManagement {

    public static void manage() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |       ** DOCTOR MANAGEMENT **          |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |   [1]  ->  Add New Doctor              |");
            System.out.println("  |   [2]  ->  View All Doctors            |");
            System.out.println("  |   [3]  ->  Search Doctor               |");
            System.out.println("  |   [4]  ->  Update Doctor               |");
            System.out.println("  |   [5]  ->  Delete Doctor               |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |   [6]  ->  BACK TO MAIN MENU           |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.print("\n  >> Enter Your Choice: ");

            choice = scanner.nextInt();

            System.out.println("\n  ----------------------------------------");

            switch(choice) {
                case 1 -> addDoctor(scanner);
                case 2 -> viewDoctors();
                case 3 -> searchDoctor(scanner);
                case 4 -> updateDoctor(scanner);
                case 5 -> deleteDoctor(scanner);
                case 6 -> System.out.println("  >> Going Back to Main Menu...");
                default -> System.out.println("  >> [X] Invalid Choice! Try Again!");
            }

        } while(choice != 6);
    }

    // ADD DOCTOR
    private static void addDoctor(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> ADD NEW DOCTOR <<           |");
        System.out.println("  *========================================*");

        scanner.nextLine();

        System.out.print("  Enter Doctor Name        : ");
        String name = scanner.nextLine();

        System.out.print("  Enter Gender (Male/Female): ");
        String gender = scanner.nextLine();

        System.out.print("  Enter Specialization     : ");
        String specialization = scanner.nextLine();

        System.out.print("  Enter Phone Number       : ");
        String phone = scanner.nextLine();

        System.out.print("  Enter Email              : ");
        String email = scanner.nextLine();

        System.out.print("  Enter Address            : ");
        String address = scanner.nextLine();

        System.out.print("  Enter Salary             : ");
        double salary = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("  Enter Qualification      : ");
        String qualification = scanner.nextLine();

        System.out.print("  Enter Experience (years) : ");
        int experience = scanner.nextInt();

        String query = "INSERT INTO Doctor "
                + "(AdminID, DoctorName, Gender, Specialization, PhoneNumber, Email, Address, Salary, Qualification, Experience) "
                + "VALUES (1, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setString(2, gender);
            stmt.setString(3, specialization);
            stmt.setString(4, phone);
            stmt.setString(5, email);
            stmt.setString(6, address);
            stmt.setDouble(7, salary);
            stmt.setString(8, qualification);
            stmt.setInt(9, experience);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Doctor Added Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // VIEW ALL DOCTORS
    private static void viewDoctors() {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> ALL DOCTORS LIST <<         |");
        System.out.println("  *========================================*");

        String query = "SELECT * FROM Doctor";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("  %-5s %-20s %-8s %-20s %-15s%n",
                    "ID", "Name", "Gender", "Specialization", "Phone");
            System.out.println("  ----------------------------------------------------------------");

            while(rs.next()) {
                System.out.printf("  %-5d %-20s %-8s %-20s %-15s%n",
                        rs.getInt("DoctorID"),
                        rs.getString("DoctorName"),
                        rs.getString("Gender"),
                        rs.getString("Specialization"),
                        rs.getString("PhoneNumber"));
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // SEARCH DOCTOR
    private static void searchDoctor(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> SEARCH DOCTOR <<            |");
        System.out.println("  *========================================*");

        scanner.nextLine();
        System.out.print("  Enter Doctor Name to Search: ");
        String name = scanner.nextLine();

        String query = "SELECT * FROM Doctor WHERE DoctorName LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + name + "%");
            ResultSet rs = stmt.executeQuery();

            System.out.printf("  %-5s %-20s %-8s %-20s %-15s%n",
                    "ID", "Name", "Gender", "Specialization", "Phone");
            System.out.println("  ----------------------------------------------------------------");

            while(rs.next()) {
                System.out.printf("  %-5d %-20s %-8s %-20s %-15s%n",
                        rs.getInt("DoctorID"),
                        rs.getString("DoctorName"),
                        rs.getString("Gender"),
                        rs.getString("Specialization"),
                        rs.getString("PhoneNumber"));
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // UPDATE DOCTOR
    private static void updateDoctor(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> UPDATE DOCTOR <<            |");
        System.out.println("  *========================================*");

        System.out.print("  Enter Doctor ID to Update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("  Enter New Phone Number   : ");
        String phone = scanner.nextLine();

        System.out.print("  Enter New Specialization : ");
        String specialization = scanner.nextLine();

        System.out.print("  Enter New Salary         : ");
        double salary = scanner.nextDouble();

        String query = "UPDATE Doctor SET PhoneNumber=?, Specialization=?, Salary=? WHERE DoctorID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, phone);
            stmt.setString(2, specialization);
            stmt.setDouble(3, salary);
            stmt.setInt(4, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Doctor Updated Successfully!");
            } else {
                System.out.println("\n  >> [X] Doctor ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // DELETE DOCTOR
    private static void deleteDoctor(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> DELETE DOCTOR <<            |");
        System.out.println("  *========================================*");

        System.out.print("  Enter Doctor ID to Delete: ");
        int id = scanner.nextInt();

        String query = "DELETE FROM Doctor WHERE DoctorID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Doctor Deleted Successfully!");
            } else {
                System.out.println("\n  >> [X] Doctor ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }
}
