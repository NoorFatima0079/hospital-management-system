import java.sql.*;
import java.util.Scanner;

public class StaffManagement {

    public static void manage() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |        ** STAFF MANAGEMENT **          |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |   [1]  ->  Add New Staff               |");
            System.out.println("  |   [2]  ->  View All Staff              |");
            System.out.println("  |   [3]  ->  Search Staff                |");
            System.out.println("  |   [4]  ->  Update Staff                |");
            System.out.println("  |   [5]  ->  Delete Staff                |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |   [6]  ->  BACK TO MAIN MENU           |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.print("\n  >> Enter Your Choice: ");

            choice = scanner.nextInt();

            System.out.println("\n  ----------------------------------------");

            switch(choice) {
                case 1 -> addStaff(scanner);
                case 2 -> viewStaff();
                case 3 -> searchStaff(scanner);
                case 4 -> updateStaff(scanner);
                case 5 -> deleteStaff(scanner);
                case 6 -> System.out.println("  >> Going Back to Main Menu...");
                default -> System.out.println("  >> [X] Invalid Choice! Try Again!");
            }

        } while(choice != 6);
    }

    // ADD STAFF
    private static void addStaff(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> ADD NEW STAFF <<            |");
        System.out.println("  *========================================*");

        scanner.nextLine();

        System.out.print("  Enter Staff Name         : ");
        String name = scanner.nextLine();

        System.out.print("  Enter Gender (Male/Female): ");
        String gender = scanner.nextLine();

        System.out.print("  Enter Phone Number       : ");
        String phone = scanner.nextLine();

        System.out.print("  Enter Email              : ");
        String email = scanner.nextLine();

        System.out.print("  Enter Address            : ");
        String address = scanner.nextLine();

        System.out.print("  Enter Salary             : ");
        double salary = scanner.nextDouble();

        String query = "INSERT INTO Staff (StaffName, Gender, PhoneNumber, Email, Address, Salary) "
                     + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setString(2, gender);
            stmt.setString(3, phone);
            stmt.setString(4, email);
            stmt.setString(5, address);
            stmt.setDouble(6, salary);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("\n  >> [+] Staff Added Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // VIEW STAFF
    private static void viewStaff() {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> ALL STAFF LIST <<           |");
        System.out.println("  *========================================*");

        String query = "SELECT * FROM Staff";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("  %-5s %-20s %-8s %-15s %-10s%n",
                    "ID", "Name", "Gender", "Phone", "Salary");
            System.out.println("  ----------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("  %-5d %-20s %-8s %-15s %-10.2f%n",
                        rs.getInt("StaffID"),
                        rs.getString("StaffName"),
                        rs.getString("Gender"),
                        rs.getString("PhoneNumber"),
                        rs.getDouble("Salary"));
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // SEARCH STAFF
    private static void searchStaff(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> SEARCH STAFF <<             |");
        System.out.println("  *========================================*");

        scanner.nextLine();
        System.out.print("  Enter Staff Name to Search: ");
        String name = scanner.nextLine();

        String query = "SELECT * FROM Staff WHERE StaffName LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + name + "%");
            ResultSet rs = stmt.executeQuery();

            System.out.printf("  %-5s %-20s %-8s %-15s %-10s%n",
                    "ID", "Name", "Gender", "Phone", "Salary");
            System.out.println("  ----------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("  %-5d %-20s %-8s %-15s %-10.2f%n",
                        rs.getInt("StaffID"),
                        rs.getString("StaffName"),
                        rs.getString("Gender"),
                        rs.getString("PhoneNumber"),
                        rs.getDouble("Salary"));
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // UPDATE STAFF
    private static void updateStaff(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> UPDATE STAFF <<             |");
        System.out.println("  *========================================*");

        System.out.print("  Enter Staff ID to Update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("  Enter New Phone Number  : ");
        String phone = scanner.nextLine();

        System.out.print("  Enter New Salary        : ");
        double salary = scanner.nextDouble();

        String query = "UPDATE Staff SET PhoneNumber=?, Salary=? WHERE StaffID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, phone);
            stmt.setDouble(2, salary);
            stmt.setInt(3, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("\n  >> [+] Staff Updated Successfully!");
            } else {
                System.out.println("\n  >> [X] Staff ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // DELETE STAFF
    private static void deleteStaff(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> DELETE STAFF <<             |");
        System.out.println("  *========================================*");

        System.out.print("  Enter Staff ID to Delete: ");
        int id = scanner.nextInt();

        String query = "DELETE FROM Staff WHERE StaffID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("\n  >> [+] Staff Deleted Successfully!");
            } else {
                System.out.println("\n  >> [X] Staff ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }
}
