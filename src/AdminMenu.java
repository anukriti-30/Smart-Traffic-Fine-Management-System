import java.util.Scanner;

// Admin Menu - handles all admin operations
public class AdminMenu {
    private Scanner sc = new Scanner(System.in);

    public void show() {
        System.out.print("\nAdmin Username: ");
        String username = sc.nextLine();
        System.out.print("Admin Password: ");
        String password = sc.nextLine();

        if (!username.equals(DataStore.ADMIN_USERNAME) || !password.equals(DataStore.ADMIN_PASSWORD)) {
            System.out.println("Invalid admin credentials!");
            return;
        }

        System.out.println("\nWelcome, Admin!");
        boolean running = true;

        while (running) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Officer");
            System.out.println("2. View All Officers");
            System.out.println("3. Remove Officer");
            System.out.println("4. View All Vehicles");
            System.out.println("5. View All Violations");
            System.out.println("6. Generate Report");
            System.out.println("7. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addOfficer();
                case 2 -> viewOfficers();
                case 3 -> removeOfficer();
                case 4 -> viewAllVehicles();
                case 5 -> viewAllViolations();
                case 6 -> ReportGenerator.generateReport();
                case 7 -> { System.out.println("Logged out."); running = false; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void addOfficer() {
        System.out.println("\n--- Add New Officer ---");
        System.out.print("Name        : "); String name = sc.nextLine();
        System.out.print("Phone       : "); String phone = sc.nextLine();
        System.out.print("Username    : "); String username = sc.nextLine();
        System.out.print("Password    : "); String password = sc.nextLine();
        System.out.print("Badge No    : "); String badge = sc.nextLine();
        System.out.print("Station     : "); String station = sc.nextLine();

        DataStore.officers.add(new Officer(name, phone, username, password, badge, station));
        System.out.println("Officer added successfully!");
    }

    private void viewOfficers() {
        if (DataStore.officers.isEmpty()) {
            System.out.println("No officers registered.");
            return;
        }
        System.out.println("\n--- All Officers ---");
        for (Officer o : DataStore.officers) {
            System.out.println("Name: " + o.getName() +
                    " | Badge: " + o.getBadgeNumber() +
                    " | Station: " + o.getStation() +
                    " | Username: " + o.getUsername());
        }
    }

    private void removeOfficer() {
        System.out.print("Enter officer username to remove: ");
        String username = sc.nextLine();
        boolean removed = DataStore.officers.removeIf(o -> o.getUsername().equals(username));
        System.out.println(removed ? "Officer removed." : "Officer not found.");
    }

    private void viewAllVehicles() {
        if (DataStore.vehicles.isEmpty()) {
            System.out.println("No vehicles registered.");
            return;
        }
        System.out.println("\n--- All Registered Vehicles ---");
        for (Vehicle v : DataStore.vehicles) v.display();
    }

    private void viewAllViolations() {
        if (DataStore.violations.isEmpty()) {
            System.out.println("No violations recorded.");
            return;
        }
        System.out.println("\n--- All Violations ---");
        for (Violation v : DataStore.violations) v.display();
    }
}
