import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

// ReportGenerator - generates violation summary reports
public class ReportGenerator {

    public static void generateReport() {
        int total = DataStore.violations.size();
        int paid = 0, unpaid = 0;
        double totalFines = 0, collectedFines = 0, pendingFines = 0;

        for (Violation v : DataStore.violations) {
            totalFines += v.getFineAmount();
            if (v.getStatus().equals("PAID")) {
                paid++;
                collectedFines += v.getFineAmount();
            } else {
                unpaid++;
                pendingFines += v.getFineAmount();
            }
        }

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║       TRAFFIC VIOLATION REPORT           ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf ("║  Total Violations   : %-20d║%n", total);
        System.out.printf ("║  Paid               : %-20d║%n", paid);
        System.out.printf ("║  Unpaid             : %-20d║%n", unpaid);
        System.out.printf ("║  Total Fines        : Rs. %-17.2f║%n", totalFines);
        System.out.printf ("║  Collected          : Rs. %-17.2f║%n", collectedFines);
        System.out.printf ("║  Pending            : Rs. %-17.2f║%n", pendingFines);
        System.out.println("╚══════════════════════════════════════════╝");

        System.out.println("\n--- UNPAID VIOLATIONS ---");
        boolean found = false;
        for (Violation v : DataStore.violations) {
            if (v.getStatus().equals("UNPAID")) {
                System.out.println("ID: " + v.getViolationID() +
                        " | Vehicle: " + v.getVehicleNumber() +
                        " | Fine: Rs." + v.getFineAmount() +
                        " | Type: " + v.getViolationType());
                found = true;
            }
        }
        if (!found) System.out.println("No unpaid violations.");

        saveReportToFile(total, paid, unpaid, totalFines, collectedFines, pendingFines);
    }

    private static void saveReportToFile(int total, int paid, int unpaid,
                                          double totalFines, double collected, double pending) {
        new File("data").mkdirs();
        String filename = "data/report_" +
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMyyyyHHmm")) + ".txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("TRAFFIC FINE MANAGEMENT SYSTEM - REPORT");
            pw.println("Generated: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
            pw.println("========================================");
            pw.println("Total Violations : " + total);
            pw.println("Paid             : " + paid);
            pw.println("Unpaid           : " + unpaid);
            pw.printf ("Total Fines      : Rs. %.2f%n", totalFines);
            pw.printf ("Collected        : Rs. %.2f%n", collected);
            pw.printf ("Pending          : Rs. %.2f%n", pending);
            pw.println("\nAll Violations:");
            for (Violation v : DataStore.violations) {
                pw.println(v.toString());
            }
            System.out.println("\nReport saved to: " + filename);
        } catch (IOException e) {
            System.out.println("Could not save report file.");
        }
    }
}