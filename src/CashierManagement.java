import java.sql.*;
import java.util.Scanner;

public class CashierManagement {

    public static void manage() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |       ** CASHIER MANAGEMENT **         |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |   [1]  ->  Add New Cashier             |");
            System.out.println("  |   [2]  ->  View All Cashiers           |");
            System.out.println("  |   [3]  ->  Search Cashier              |");
            System.out.println("  |   [4]  ->  Update Cashier              |");
            System.out.println("  |   [5]  ->  Delete Cashier              |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |   [6]  ->  BACK TO MAIN MENU           |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.print("\n  >> Enter Your Choice: ");

            choice = scanner.nextInt();

            System.out.println("\n  ----------------------------------------");

            switch(choice) {
                case 1 -> addCashier(scanner);
                case 2 -> viewCashiers();
                case 3 -> searchCashier(scanner);
                case 4 -> updateCashier(scanner);
                case 5 -> deleteCashier(scanner);
                case 6 -> System.out.println("  >> Going Back to Main Menu...");
                default -> System.out.println("  >> [X] Invalid Choice! Try Again!");
            }

        } while(choice != 6);
    }

    // ADD CASHIER
    private static void addCashier(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> ADD NEW CASHIER <<          |");
        System.out.println("  *========================================*");

        scanner.nextLine();

        System.out.print("  Enter Cashier Name       : ");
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
        scanner.nextLine();

        System.out.print("  Enter Shift Time         : ");
        String shift = scanner.nextLine();

        String query = "INSERT INTO Cashier "
                + "(AdminID, CashierName, Gender, PhoneNumber, Email, Address, Salary, ShiftTime) "
                + "VALUES (1, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setString(2, gender);
            stmt.setString(3, phone);
            stmt.setString(4, email);
            stmt.setString(5, address);
            stmt.setDouble(6, salary);
            stmt.setString(7, shift);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Cashier Added Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // VIEW ALL CASHIERS
    private static void viewCashiers() {
        System.out.println("\n  *========================================*");
        System.out.println("  |        >> ALL CASHIERS LIST <<         |");
        System.out.println("  *========================================*");

        String query = "SELECT * FROM Cashier";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("  %-5s %-20s %-8s %-15s %-10s%n",
                    "ID", "Name", "Gender", "Phone", "Shift");
            System.out.println("  ----------------------------------------------------------------");

            while(rs.next()) {
                System.out.printf("  %-5d %-20s %-8s %-15s %-10s%n",
                        rs.getInt("CashierID"),
                        rs.getString("CashierName"),
                        rs.getString("Gender"),
                        rs.getString("PhoneNumber"),
                        rs.getString("ShiftTime"));
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // SEARCH CASHIER
    private static void searchCashier(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> SEARCH CASHIER <<           |");
        System.out.println("  *========================================*");

        scanner.nextLine();
        System.out.print("  Enter Cashier Name to Search: ");
        String name = scanner.nextLine();

        String query = "SELECT * FROM Cashier WHERE CashierName LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + name + "%");
            ResultSet rs = stmt.executeQuery();

            System.out.printf("  %-5s %-20s %-8s %-15s %-10s%n",
                    "ID", "Name", "Gender", "Phone", "Shift");
            System.out.println("  ----------------------------------------------------------------");

            while(rs.next()) {
                System.out.printf("  %-5d %-20s %-8s %-15s %-10s%n",
                        rs.getInt("CashierID"),
                        rs.getString("CashierName"),
                        rs.getString("Gender"),
                        rs.getString("PhoneNumber"),
                        rs.getString("ShiftTime"));
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // UPDATE CASHIER
    private static void updateCashier(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> UPDATE CASHIER <<           |");
        System.out.println("  *========================================*");

        System.out.print("  Enter Cashier ID to Update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("  Enter New Phone Number   : ");
        String phone = scanner.nextLine();

        System.out.print("  Enter New Shift Time     : ");
        String shift = scanner.nextLine();

        System.out.print("  Enter New Salary         : ");
        double salary = scanner.nextDouble();

        String query = "UPDATE Cashier SET PhoneNumber=?, ShiftTime=?, Salary=? WHERE CashierID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, phone);
            stmt.setString(2, shift);
            stmt.setDouble(3, salary);
            stmt.setInt(4, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Cashier Updated Successfully!");
            } else {
                System.out.println("\n  >> [X] Cashier ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // DELETE CASHIER
    private static void deleteCashier(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> DELETE CASHIER <<           |");
        System.out.println("  *========================================*");

        System.out.print("  Enter Cashier ID to Delete: ");
        int id = scanner.nextInt();

        String query = "DELETE FROM Cashier WHERE CashierID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Cashier Deleted Successfully!");
            } else {
                System.out.println("\n  >> [X] Cashier ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }
}
