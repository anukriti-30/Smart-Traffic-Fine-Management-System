import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("   SMART TRAFFIC FINE MANAGEMENT SYSTEM    ");
        System.out.println("============================================");

        FileHandler.loadData();

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Admin Login");
            System.out.println("2. Officer Login");
            System.out.println("3. Vehicle Owner Portal");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> new AdminMenu().show();
                case 2 -> new OfficerMenu().show();
                case 3 -> new OwnerMenu().show();
                case 4 -> {
                    FileHandler.saveData();
                    System.out.println("\nData saved. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }
}