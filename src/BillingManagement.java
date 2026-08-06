import java.sql.*;
import java.util.Scanner;

public class BillingManagement {

    public static void manage() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |       ** BILLING MANAGEMENT **         |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |   [1]  ->  Add InPatient Bill          |");
            System.out.println("  |   [2]  ->  Add OutPatient Bill         |");
            System.out.println("  |   [3]  ->  View InPatient Bills        |");
            System.out.println("  |   [4]  ->  View OutPatient Bills       |");
            System.out.println("  |   [5]  ->  Update Bill Status          |");
            System.out.println("  |   [6]  ->  Delete Bill                 |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |   [7]  ->  BACK TO MAIN MENU           |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.print("\n  >> Enter Your Choice: ");

            choice = scanner.nextInt();

            System.out.println("\n  ----------------------------------------");

            switch(choice) {
                case 1 -> addInPatientBill(scanner);
                case 2 -> addOutPatientBill(scanner);
                case 3 -> viewInPatientBills();
                case 4 -> viewOutPatientBills();
                case 5 -> updateBillStatus(scanner);
                case 6 -> deleteBill(scanner);
                case 7 -> System.out.println("  >> Going Back to Main Menu...");
                default -> System.out.println("  >> [X] Invalid Choice! Try Again!");
            }

        } while(choice != 7);
    }

    // ADD INPATIENT BILL
    private static void addInPatientBill(Scanner scanner) {

        System.out.println("\n  *========================================*");
        System.out.println("  |      >> ADD INPATIENT BILL <<          |");
        System.out.println("  *========================================*");

        System.out.print("  Enter InPatient ID       : ");
        int patientId = scanner.nextInt();

        System.out.print("  Enter Cashier ID         : ");
        int cashierId = scanner.nextInt();

        System.out.print("  Enter Room Charges       : ");
        double roomCharges = scanner.nextDouble();

        System.out.print("  Enter Medicine Charges   : ");
        double medicineCharges = scanner.nextDouble();

        System.out.print("  Enter Doctor Charges     : ");
        double doctorCharges = scanner.nextDouble();

        System.out.print("  Enter Test Charges       : ");
        double testCharges = scanner.nextDouble();

        System.out.print("  Enter Other Charges      : ");
        double otherCharges = scanner.nextDouble();

        System.out.print("  Enter Paid Amount        : ");
        double paidAmount = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("  Enter Payment Method     : ");
        String paymentMethod = scanner.nextLine();

        double totalAmount = roomCharges + medicineCharges + doctorCharges + testCharges + otherCharges;
        double remainingAmount = totalAmount - paidAmount;
        String paymentStatus = remainingAmount <= 0 ? "Paid" : "Unpaid";

        String query = "INSERT INTO InPatientBilling "
                + "(InPatientID, CashierID, RoomCharges, MedicineCharges, DoctorCharges, "
                + "TestCharges, OtherCharges, TotalAmount, PaidAmount, RemainingAmount, "
                + "PaymentStatus, PaymentMethod) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, patientId);
            stmt.setInt(2, cashierId);
            stmt.setDouble(3, roomCharges);
            stmt.setDouble(4, medicineCharges);
            stmt.setDouble(5, doctorCharges);
            stmt.setDouble(6, testCharges);
            stmt.setDouble(7, otherCharges);
            stmt.setDouble(8, totalAmount);
            stmt.setDouble(9, paidAmount);
            stmt.setDouble(10, remainingAmount);
            stmt.setString(11, paymentStatus);
            stmt.setString(12, paymentMethod);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Bill Added Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // ADD OUTPATIENT BILL
    private static void addOutPatientBill(Scanner scanner) {

        System.out.println("\n  *========================================*");
        System.out.println("  |      >> ADD OUTPATIENT BILL <<         |");
        System.out.println("  *========================================*");

        System.out.print("  Enter OutPatient ID          : ");
        int patientId = scanner.nextInt();

        System.out.print("  Enter Cashier ID             : ");
        int cashierId = scanner.nextInt();

        System.out.print("  Enter Consultation Charges   : ");
        double consultationCharges = scanner.nextDouble();

        System.out.print("  Enter Medicine Charges       : ");
        double medicineCharges = scanner.nextDouble();

        System.out.print("  Enter Doctor Charges         : ");
        double doctorCharges = scanner.nextDouble();

        System.out.print("  Enter Test Charges           : ");
        double testCharges = scanner.nextDouble();

        System.out.print("  Enter Other Charges          : ");
        double otherCharges = scanner.nextDouble();

        System.out.print("  Enter Paid Amount            : ");
        double paidAmount = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("  Enter Payment Method         : ");
        String paymentMethod = scanner.nextLine();

        double totalAmount = consultationCharges + medicineCharges + doctorCharges + testCharges + otherCharges;
        double remainingAmount = totalAmount - paidAmount;
        String paymentStatus = remainingAmount <= 0 ? "Paid" : "Unpaid";

        String query = "INSERT INTO OutPatientBilling "
                + "(OutPatientID, CashierID, ConsultationCharges, MedicineCharges, DoctorCharges, "
                + "TestCharges, OtherCharges, TotalAmount, PaidAmount, RemainingAmount, "
                + "PaymentStatus, PaymentMethod) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, patientId);
            stmt.setInt(2, cashierId);
            stmt.setDouble(3, consultationCharges);
            stmt.setDouble(4, medicineCharges);
            stmt.setDouble(5, doctorCharges);
            stmt.setDouble(6, testCharges);
            stmt.setDouble(7, otherCharges);
            stmt.setDouble(8, totalAmount);
            stmt.setDouble(9, paidAmount);
            stmt.setDouble(10, remainingAmount);
            stmt.setString(11, paymentStatus);
            stmt.setString(12, paymentMethod);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Bill Added Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // VIEW INPATIENT BILLS
    private static void viewInPatientBills() {

        System.out.println("\n  *========================================*");
        System.out.println("  |      >> ALL INPATIENT BILLS <<         |");
        System.out.println("  *========================================*");

        String query = "SELECT * FROM InPatientBilling";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("  %-5s %-10s %-10s %-10s %-10s %-10s%n",
                    "ID", "PatientID", "Total", "Paid", "Remaining", "Status");

            System.out.println("  ----------------------------------------------------------------");

            while(rs.next()) {
                System.out.printf("  %-5d %-10d %-10.2f %-10.2f %-10.2f %-10s%n",
                        rs.getInt("BillID"),
                        rs.getInt("InPatientID"),
                        rs.getDouble("TotalAmount"),
                        rs.getDouble("PaidAmount"),
                        rs.getDouble("RemainingAmount"),
                        rs.getString("PaymentStatus"));
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // VIEW OUTPATIENT BILLS
    private static void viewOutPatientBills() {

        System.out.println("\n  *========================================*");
        System.out.println("  |      >> ALL OUTPATIENT BILLS <<        |");
        System.out.println("  *========================================*");

        String query = "SELECT * FROM OutPatientBilling";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("  %-5s %-10s %-10s %-10s %-10s %-10s%n",
                    "ID", "PatientID", "Total", "Paid", "Remaining", "Status");

            System.out.println("  ----------------------------------------------------------------");

            while(rs.next()) {
                System.out.printf("  %-5d %-10d %-10.2f %-10.2f %-10.2f %-10s%n",
                        rs.getInt("BillID"),
                        rs.getInt("OutPatientID"),
                        rs.getDouble("TotalAmount"),
                        rs.getDouble("PaidAmount"),
                        rs.getDouble("RemainingAmount"),
                        rs.getString("PaymentStatus"));
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // UPDATE BILL STATUS
    private static void updateBillStatus(Scanner scanner) {

        System.out.println("\n  *========================================*");
        System.out.println("  |       >> UPDATE BILL STATUS <<         |");
        System.out.println("  *========================================*");

        System.out.println("  [1] -> InPatient Bill");
        System.out.println("  [2] -> OutPatient Bill");

        System.out.print("\n  >> Enter Choice: ");
        int type = scanner.nextInt();

        System.out.print("  Enter Bill ID to Update  : ");
        int id = scanner.nextInt();

        System.out.print("  Enter New Paid Amount    : ");
        double paidAmount = scanner.nextDouble();

        String table = (type == 1) ? "InPatientBilling" : "OutPatientBilling";

        String query = "UPDATE " + table + " SET PaidAmount=?, "
                + "RemainingAmount=TotalAmount-?, "
                + "PaymentStatus=CASE WHEN TotalAmount<=? THEN 'Paid' ELSE 'Unpaid' END "
                + "WHERE BillID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setDouble(1, paidAmount);
            stmt.setDouble(2, paidAmount);
            stmt.setDouble(3, paidAmount);
            stmt.setInt(4, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Bill Updated Successfully!");
            } else {
                System.out.println("\n  >> [X] Bill ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }

    // DELETE BILL
    private static void deleteBill(Scanner scanner) {

        System.out.println("\n  *========================================*");
        System.out.println("  |         >> DELETE BILL <<              |");
        System.out.println("  *========================================*");

        System.out.println("  [1] -> InPatient Bill");
        System.out.println("  [2] -> OutPatient Bill");

        System.out.print("\n  >> Enter Choice: ");
        int type = scanner.nextInt();

        System.out.print("  Enter Bill ID to Delete  : ");
        int id = scanner.nextInt();

        String table = (type == 1) ? "InPatientBilling" : "OutPatientBilling";

        String query = "DELETE FROM " + table + " WHERE BillID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();
            if(rows > 0) {
                System.out.println("\n  >> [+] Bill Deleted Successfully!");
            } else {
                System.out.println("\n  >> [X] Bill ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("  >> [X] Error: " + e.getMessage());
        }
    }
}
