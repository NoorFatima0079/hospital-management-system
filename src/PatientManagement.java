import java.sql.*;
import java.util.Scanner;

public class PatientManagement {

    public static void manage() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |       ** PATIENT MANAGEMENT **         |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |   [1]  ->  Add New Patient             |");
            System.out.println("  |   [2]  ->  View All Patients           |");
            System.out.println("  |   [3]  ->  Search Patient              |");
            System.out.println("  |   [4]  ->  Update Patient              |");
            System.out.println("  |   [5]  ->  Delete Patient              |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |   [6]  ->  BACK TO MAIN MENU           |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.print("\n  >> Enter Your Choice: ");

            choice = scanner.nextInt();

            System.out.println("\n  ----------------------------------------");

            switch(choice) {
                case 1 -> addPatient(scanner);
                case 2 -> viewPatients();
                case 3 -> searchPatient(scanner);
                case 4 -> updatePatient(scanner);
                case 5 -> deletePatient(scanner);
                case 6 -> System.out.println("  >> Going Back to Main Menu...");
                default -> System.out.println("  >> [X] Invalid Choice! Try Again!");
            }

        } while(choice != 6);
    }

    // ADD PATIENT
    private static void addPatient(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> ADD NEW PATIENT <<          |");
        System.out.println("  *========================================*");

        scanner.nextLine();

        System.out.print("  Enter Patient Name    : ");
        String name = scanner.nextLine();

        System.out.print("  Enter Gender(Male/Female): ");
        String gender = scanner.nextLine();

        System.out.print("  Enter Age             : ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("  Enter Phone Number    : ");
        String phone = scanner.nextLine();

        System.out.print("  Enter Address         : ");
        String address = scanner.nextLine();

        System.out.print("  Enter Disease         : ");
        String disease = scanner.nextLine();

        System.out.print("  Enter Doctor ID       : ");
        int doctorId = scanner.nextInt();

        System.out.print("  Enter Room ID         : ");
        int roomId = scanner.nextInt();

        String query = "INSERT INTO InPatient "
                + "(DoctorID, RoomID, PatientName, Gender, Age, PhoneNumber, Address, Disease, AdmissionDate, PatientStatus) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, GETDATE(), 'Admitted')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, doctorId);
            stmt.setInt(2, roomId);
            stmt.setString(3, name);
            stmt.setString(4, gender);
            stmt.setInt(5, age);
            stmt.setString(6, phone);
            stmt.setString(7, address);
            stmt.setString(8, disease);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Patient Added Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // VIEW ALL PATIENTS
    private static void viewPatients() {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> ALL PATIENTS LIST <<        |");
        System.out.println("  *========================================*");

        String query = "SELECT * FROM InPatient";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("  %-5s %-20s %-8s %-5s %-15s %-15s%n",
                    "ID", "Name", "Gender", "Age", "Phone", "Disease");
            System.out.println("  ----------------------------------------------------------------");

            while(rs.next()) {
                System.out.printf("  %-5d %-20s %-8s %-5d %-15s %-15s%n",
                        rs.getInt("InPatientID"),
                        rs.getString("PatientName"),
                        rs.getString("Gender"),
                        rs.getInt("Age"),
                        rs.getString("PhoneNumber"),
                        rs.getString("Disease"));
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // SEARCH PATIENT
    private static void searchPatient(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> SEARCH PATIENT <<           |");
        System.out.println("  *========================================*");

        scanner.nextLine();
        System.out.print("  Enter Patient Name to Search: ");
        String name = scanner.nextLine();

        String query = "SELECT * FROM InPatient WHERE PatientName LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + name + "%");
            ResultSet rs = stmt.executeQuery();

            System.out.printf("  %-5s %-20s %-8s %-5s %-15s %-15s%n",
                    "ID", "Name", "Gender", "Age", "Phone", "Disease");
            System.out.println("  ----------------------------------------------------------------");

            while(rs.next()) {
                System.out.printf("  %-5d %-20s %-8s %-5d %-15s %-15s%n",
                        rs.getInt("InPatientID"),
                        rs.getString("PatientName"),
                        rs.getString("Gender"),
                        rs.getInt("Age"),
                        rs.getString("PhoneNumber"),
                        rs.getString("Disease"));
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // UPDATE PATIENT
    private static void updatePatient(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> UPDATE PATIENT <<           |");
        System.out.println("  *========================================*");

        System.out.print("  Enter Patient ID to Update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("  Enter New Phone Number : ");
        String phone = scanner.nextLine();

        System.out.print("  Enter New Address      : ");
        String address = scanner.nextLine();

        System.out.print("  Enter New Disease      : ");
        String disease = scanner.nextLine();

        String query = "UPDATE InPatient SET PhoneNumber=?, Address=?, Disease=? WHERE InPatientID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, phone);
            stmt.setString(2, address);
            stmt.setString(3, disease);
            stmt.setInt(4, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Patient Updated Successfully!");
            } else {
                System.out.println("\n  >> [X] Patient ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // DELETE PATIENT
    private static void deletePatient(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> DELETE PATIENT <<           |");
        System.out.println("  *========================================*");

        System.out.print("  Enter Patient ID to Delete: ");
        int id = scanner.nextInt();

        String query = "DELETE FROM InPatient WHERE InPatientID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Patient Deleted Successfully!");
            } else {
                System.out.println("\n  >> [X] Patient ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }
}
