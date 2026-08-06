import java.sql.*;
import java.util.Scanner;

public class RoomManagement {

    public static void manage() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |        ** ROOM MANAGEMENT **           |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |   [1]  ->  Add New Room                |");
            System.out.println("  |   [2]  ->  View All Rooms              |");
            System.out.println("  |   [3]  ->  Search Room                 |");
            System.out.println("  |   [4]  ->  Update Room                 |");
            System.out.println("  |   [5]  ->  Delete Room                 |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |   [6]  ->  BACK TO MAIN MENU           |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.print("\n  >> Enter Your Choice: ");

            choice = scanner.nextInt();

            System.out.println("\n  ----------------------------------------");

            switch(choice) {
                case 1 -> addRoom(scanner);
                case 2 -> viewRooms();
                case 3 -> searchRoom(scanner);
                case 4 -> updateRoom(scanner);
                case 5 -> deleteRoom(scanner);
                case 6 -> System.out.println("  >> Going Back to Main Menu...");
                default -> System.out.println("  >> [X] Invalid Choice! Try Again!");
            }

        } while(choice != 6);
    }

    // ADD ROOM
    private static void addRoom(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> ADD NEW ROOM <<             |");
        System.out.println("  *========================================*");

        scanner.nextLine();

        System.out.print("  Enter Room Number        : ");
        String roomNumber = scanner.nextLine();

        System.out.print("  Enter Room Type          : ");
        String roomType = scanner.nextLine();

        System.out.print("  Enter Capacity           : ");
        int capacity = scanner.nextInt();

        System.out.print("  Enter Available Beds     : ");
        int availableBeds = scanner.nextInt();

        System.out.print("  Enter Charges Per Day    : ");
        double charges = scanner.nextDouble();

        System.out.print("  Enter Floor Number       : ");
        int floor = scanner.nextInt();
        scanner.nextLine();

        System.out.print("  Enter Description        : ");
        String description = scanner.nextLine();

        String query = "INSERT INTO Room "
                + "(RoomNumber, RoomType, Capacity, AvailableBeds, RoomStatus, RoomChargesPerDay, FloorNumber, Description) "
                + "VALUES (?, ?, ?, ?, 'Available', ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, roomNumber);
            stmt.setString(2, roomType);
            stmt.setInt(3, capacity);
            stmt.setInt(4, availableBeds);
            stmt.setDouble(5, charges);
            stmt.setInt(6, floor);
            stmt.setString(7, description);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Room Added Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // VIEW ALL ROOMS
    private static void viewRooms() {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> ALL ROOMS LIST <<           |");
        System.out.println("  *========================================*");

        String query = "SELECT * FROM Room";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("  %-5s %-10s %-15s %-10s %-10s %-10s%n",
                    "ID", "Room No", "Type", "Capacity", "Beds", "Status");
            System.out.println("  ----------------------------------------------------------------");

            while(rs.next()) {
                System.out.printf("  %-5d %-10s %-15s %-10d %-10d %-10s%n",
                        rs.getInt("RoomID"),
                        rs.getString("RoomNumber"),
                        rs.getString("RoomType"),
                        rs.getInt("Capacity"),
                        rs.getInt("AvailableBeds"),
                        rs.getString("RoomStatus"));
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // SEARCH ROOM
    private static void searchRoom(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> SEARCH ROOM <<              |");
        System.out.println("  *========================================*");

        scanner.nextLine();
        System.out.print("  Enter Room Type to Search: ");
        String roomType = scanner.nextLine();

        String query = "SELECT * FROM Room WHERE RoomType LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + roomType + "%");
            ResultSet rs = stmt.executeQuery();

            System.out.printf("  %-5s %-10s %-15s %-10s %-10s %-10s%n",
                    "ID", "Room No", "Type", "Capacity", "Beds", "Status");
            System.out.println("  ----------------------------------------------------------------");

            while(rs.next()) {
                System.out.printf("  %-5d %-10s %-15s %-10d %-10d %-10s%n",
                        rs.getInt("RoomID"),
                        rs.getString("RoomNumber"),
                        rs.getString("RoomType"),
                        rs.getInt("Capacity"),
                        rs.getInt("AvailableBeds"),
                        rs.getString("RoomStatus"));
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // UPDATE ROOM
    private static void updateRoom(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> UPDATE ROOM <<              |");
        System.out.println("  *========================================*");

        System.out.print("  Enter Room ID to Update  : ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("  Enter New Room Status    : ");
        String status = scanner.nextLine();

        System.out.print("  Enter New Available Beds : ");
        int beds = scanner.nextInt();

        System.out.print("  Enter New Charges Per Day: ");
        double charges = scanner.nextDouble();

        String query = "UPDATE Room SET RoomStatus=?, AvailableBeds=?, RoomChargesPerDay=? WHERE RoomID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, status);
            stmt.setInt(2, beds);
            stmt.setDouble(3, charges);
            stmt.setInt(4, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Room Updated Successfully!");
            } else {
                System.out.println("\n  >> [X] Room ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // DELETE ROOM
    private static void deleteRoom(Scanner scanner) {
        System.out.println("\n  *========================================*");
        System.out.println("  |         >> DELETE ROOM <<              |");
        System.out.println("  *========================================*");

        System.out.print("  Enter Room ID to Delete  : ");
        int id = scanner.nextInt();

        String query = "DELETE FROM Room WHERE RoomID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Room Deleted Successfully!");
            } else {
                System.out.println("\n  >> [X] Room ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }
}
