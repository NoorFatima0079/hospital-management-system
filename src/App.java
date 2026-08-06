import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |   ** HOSPITAL MANAGEMENT SYSTEM **     |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |                                        |");
            System.out.println("  |   [1]  ->  Patient Management          |");
            System.out.println("  |   [2]  ->  Doctor Management           |");
            System.out.println("  |   [3]  ->  Staff Management            |");
            System.out.println("  |   [4]  ->  Room Management             |");
            System.out.println("  |   [5]  ->  Cashier Management          |");
            System.out.println("  |   [6]  ->  Billing Management          |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.println("  |   [7]  ->  EXIT                        |");
            System.out.println("  |                                        |");
            System.out.println("  *========================================*");
            System.out.print("\n  >> Enter Your Choice: ");

            choice = scanner.nextInt();

            System.out.println("\n  ----------------------------------------");

            switch(choice) {
                case 1 -> PatientManagement.manage();
                case 2 -> DoctorManagement.manage();
                case 3 -> StaffManagement.manage();
                case 4 -> RoomManagement.manage();
                case 5 -> CashierManagement.manage();
                case 6 -> BillingManagement.manage();
                case 7 -> {
                    System.out.println("  *========================================*");
                    System.out.println("  |                                        |");
                    System.out.println("  |   ** Thank you for using HMS! **       |");
                    System.out.println("  |   ** Goodbye! Have a great day! **     |");
                    System.out.println("  |                                        |");
                    System.out.println("  *========================================*");
                }
                default -> System.out.println("  >> [X] Invalid Choice! Please Try Again!");
            }

            System.out.println("  ----------------------------------------");

        } while(choice != 7);

        try (scanner) {
            // Scanner closed automatically
        }
    }
}