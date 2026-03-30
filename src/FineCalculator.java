// FineCalculator - Business logic for fine amounts
public class FineCalculator {

    // Calculates fine based on violation type
    public static double calculate(String violationType) {
        return switch (violationType.toUpperCase()) {
            case "SIGNAL JUMP"    -> 1000.0;
            case "SPEEDING"       -> 2000.0;
            case "NO HELMET"      -> 500.0;
            case "NO SEATBELT"    -> 500.0;
            case "WRONG PARKING"  -> 300.0;
            case "DRUNK DRIVING"  -> 10000.0;
            case "NO LICENSE"     -> 5000.0;
            case "WRONG LANE"     -> 1500.0;
            case "MOBILE USAGE"   -> 1000.0;
            default               -> 500.0;
        };
    }

    public static void displayViolationTypes() {
        System.out.println("\n===== VIOLATION TYPES & FINES =====");
        System.out.println("1.  Signal Jump      - Rs. 1000");
        System.out.println("2.  Speeding         - Rs. 2000");
        System.out.println("3.  No Helmet        - Rs. 500");
        System.out.println("4.  No Seatbelt      - Rs. 500");
        System.out.println("5.  Wrong Parking    - Rs. 300");
        System.out.println("6.  Drunk Driving    - Rs. 10000");
        System.out.println("7.  No License       - Rs. 5000");
        System.out.println("8.  Wrong Lane       - Rs. 1500");
        System.out.println("9.  Mobile Usage     - Rs. 1000");
        System.out.println("====================================");
    }

    public static String getViolationByChoice(int choice) {
        return switch (choice) {
            case 1 -> "SIGNAL JUMP";
            case 2 -> "SPEEDING";
            case 3 -> "NO HELMET";
            case 4 -> "NO SEATBELT";
            case 5 -> "WRONG PARKING";
            case 6 -> "DRUNK DRIVING";
            case 7 -> "NO LICENSE";
            case 8 -> "WRONG LANE";
            case 9 -> "MOBILE USAGE";
            default -> "OTHER";
        };
    }
}