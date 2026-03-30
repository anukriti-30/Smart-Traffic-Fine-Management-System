import java.util.ArrayList;
import java.util.Scanner;

// Owner Menu - Vehicle owner portal
public class OwnerMenu {
    private Scanner sc = new Scanner(System.in);

    public void show() {
        System.out.println("\n===== VEHICLE OWNER PORTAL =====");
        System.out.println("1. Register as Owner");
        System.out.println("2. Login");
        System.out.println("3. Back");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1 -> registerOwner();
            case 2 -> loginOwner();
            case 3 -> {}
            default -> System.out.println("Invalid choice.");
        }
    }

    private void registerOwner() {
        System.out.println("\n--- Owner Registration ---");
        System.out.print("Your Name       : "); String name = sc.nextLine();
        System.out.print("Phone           : "); String phone = sc.nextLine();
        System.out.print("Vehicle Number  : "); String vNum = sc.nextLine().toUpperCase();

        if (DataStore.findVehicle(vNum) == null) {
            System.out.println("Vehicle not found in system. Ask an officer to register it first.");
            return;
        }

        System.out.print("Create Username : "); String username = sc.nextLine();
        System.out.print("Create Password : "); String password = sc.nextLine();

        DataStore.owners.add(new VehicleOwner(name, phone, username, password, vNum));
        System.out.println("Registration successful! You can now login.");
    }

    private void loginOwner() {
        System.out.print("\nUsername: "); String username = sc.nextLine();
        System.out.print("Password: "); String password = sc.nextLine();

        VehicleOwner owner = DataStore.findOwner(username, password);
        if (owner == null) {
            System.out.println("Invalid credentials!");
            return;
        }

        System.out.println("\nWelcome, " + owner.getName() + "!");
        System.out.println("Linked Vehicle: " + owner.getVehicleNumber());

        boolean running = true;
        while (running) {
            System.out.println("\n===== OWNER MENU =====");
            System.out.println("1. View My Violations");
            System.out.println("2. Pay Fine");
            System.out.println("3. View Payment Receipt");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> viewViolations(owner);
                case 2 -> payFine(owner);
                case 3 -> viewReceipt();
                case 4 -> { System.out.println("Logged out."); running = false; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void viewViolations(VehicleOwner owner) {
        ArrayList<Violation> violations = DataStore.getViolationsForVehicle(owner.getVehicleNumber());
        if (violations.isEmpty()) {
            System.out.println("No violations found for your vehicle. Drive safe!");
            return;
        }
        System.out.println("\n--- Your Violations ---");
        for (Violation v : violations) v.display();
    }

    private void payFine(VehicleOwner owner) {
        System.out.print("\nEnter Violation ID to pay: ");
        String vid = sc.nextLine();

        Violation violation = DataStore.findViolation(vid);
        if (violation == null) {
            System.out.println("Violation ID not found.");
            return;
        }

        if (!violation.getVehicleNumber().equalsIgnoreCase(owner.getVehicleNumber())) {
            System.out.println("This violation does not belong to your vehicle.");
            return;
        }

        if (violation.getStatus().equals("PAID")) {
            System.out.println("This fine is already paid.");
            return;
        }

        System.out.println("\nViolation: " + violation.getViolationType());
        System.out.printf ("Fine Amount: Rs. %.2f%n", violation.getFineAmount());
        System.out.print("Confirm payment? (yes/no): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            violation.markAsPaid();
            System.out.println("\n✔ Fine paid successfully!");
            System.out.println("Violation ID : " + violation.getViolationID());
            System.out.printf ("Amount Paid  : Rs. %.2f%n", violation.getFineAmount());
            System.out.println("Status       : PAID");
        } else {
            System.out.println("Payment cancelled.");
        }
    }

    private void viewReceipt() {
        System.out.print("\nEnter Violation ID: ");
        String vid = sc.nextLine();

        Violation violation = DataStore.findViolation(vid);
        if (violation == null) {
            System.out.println("Violation ID not found.");
            return;
        }

        System.out.println("\n======= PAYMENT RECEIPT =======");
        System.out.println("  Violation ID   : " + violation.getViolationID());
        System.out.println("  Vehicle Number : " + violation.getVehicleNumber());
        System.out.println("  Violation Type : " + violation.getViolationType());
        System.out.printf ("  Fine Amount    : Rs. %.2f%n", violation.getFineAmount());
        System.out.println("  Date           : " + violation.getDateTime());
        System.out.println("  Status         : " + violation.getStatus());
        System.out.println("================================");
    }
}