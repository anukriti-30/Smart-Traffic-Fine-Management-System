import java.util.Scanner;

// Officer Menu - handles officer operations
public class OfficerMenu {
    private Scanner sc = new Scanner(System.in);
    private Officer loggedInOfficer;

    public void show() {
        System.out.print("\nOfficer Username: ");
        String username = sc.nextLine();
        System.out.print("Officer Password: ");
        String password = sc.nextLine();

        loggedInOfficer = DataStore.findOfficer(username, password);

        if (loggedInOfficer == null) {
            System.out.println("Invalid officer credentials!");
            return;
        }

        System.out.println("\nWelcome, Officer " + loggedInOfficer.getName() +
                " [Badge: " + loggedInOfficer.getBadgeNumber() + "]");

        boolean running = true;
        while (running) {
            System.out.println("\n===== OFFICER MENU =====");
            System.out.println("1. Register New Vehicle");
            System.out.println("2. Log Traffic Violation");
            System.out.println("3. Search Vehicle by Number");
            System.out.println("4. View My Logged Violations");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> registerVehicle();
                case 2 -> logViolation();
                case 3 -> searchVehicle();
                case 4 -> viewMyViolations();
                case 5 -> { System.out.println("Logged out."); running = false; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void registerVehicle() {
        System.out.println("\n--- Register New Vehicle ---");
        System.out.print("Vehicle Number : "); String vNum = sc.nextLine().toUpperCase();

        if (DataStore.findVehicle(vNum) != null) {
            System.out.println("Vehicle already registered!");
            return;
        }

        System.out.print("Owner Name     : "); String name = sc.nextLine();
        System.out.print("Owner Phone    : "); String phone = sc.nextLine();
        System.out.println("Vehicle Type   : 1.Car  2.Bike  3.Truck  4.Bus");
        System.out.print("Choose type    : ");
        int t = sc.nextInt(); sc.nextLine();
        String type = switch (t) { case 1 -> "Car"; case 2 -> "Bike";
                                    case 3 -> "Truck"; default -> "Bus"; };

        DataStore.vehicles.add(new Vehicle(vNum, name, phone, type));
        System.out.println("Vehicle registered successfully!");
    }

    private void logViolation() {
        System.out.println("\n--- Log Traffic Violation ---");
        System.out.print("Enter Vehicle Number: ");
        String vNum = sc.nextLine().toUpperCase();

        Vehicle vehicle = DataStore.findVehicle(vNum);
        if (vehicle == null) {
            System.out.println("Vehicle not found! Please register it first.");
            return;
        }

        System.out.println("Vehicle Owner: " + vehicle.getOwnerName());
        FineCalculator.displayViolationTypes();
        System.out.print("Choose violation (1-9): ");
        int vChoice = sc.nextInt(); sc.nextLine();

        String violationType = FineCalculator.getViolationByChoice(vChoice);
        double fine = FineCalculator.calculate(violationType);

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        Violation violation = new Violation(vNum, violationType, fine, location,
                loggedInOfficer.getBadgeNumber());
        DataStore.violations.add(violation);

        System.out.println("\nViolation logged successfully!");
        System.out.println("Violation ID : " + violation.getViolationID());
        System.out.printf ("Fine Amount  : Rs. %.2f%n", fine);
    }

    private void searchVehicle() {
        System.out.print("\nEnter Vehicle Number: ");
        String vNum = sc.nextLine().toUpperCase();

        Vehicle vehicle = DataStore.findVehicle(vNum);
        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        vehicle.display();

        var violations = DataStore.getViolationsForVehicle(vNum);
        if (violations.isEmpty()) {
            System.out.println("No violations recorded for this vehicle.");
        } else {
            System.out.println("\nViolation History:");
            for (Violation v : violations) v.display();
        }
    }

    private void viewMyViolations() {
        System.out.println("\n--- Violations Logged by Me ---");
        boolean found = false;
        for (Violation v : DataStore.violations) {
            if (v.getOfficerBadge().equals(loggedInOfficer.getBadgeNumber())) {
                v.display();
                found = true;
            }
        }
        if (!found) System.out.println("No violations logged by you yet.");
    }
}
