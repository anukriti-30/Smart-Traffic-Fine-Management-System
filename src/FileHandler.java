import java.io.*;

// FileHandler - handles all file I/O operations
public class FileHandler {

    private static final String VEHICLES_FILE   = "data/vehicles.txt";
    private static final String VIOLATIONS_FILE = "data/violations.txt";
    private static final String OFFICERS_FILE   = "data/officers.txt";
    private static final String OWNERS_FILE     = "data/owners.txt";

    public static void saveData() {
        new File("data").mkdirs();
        saveVehicles();
        saveViolations();
        saveOfficers();
        saveOwners();
        System.out.println("All data saved successfully.");
    }

    public static void loadData() {
        new File("data").mkdirs();
        loadVehicles();
        loadViolations();
        loadOfficers();
        loadOwners();
    }

    private static void saveVehicles() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(VEHICLES_FILE))) {
            for (Vehicle v : DataStore.vehicles) pw.println(v.toString());
        } catch (IOException e) { System.out.println("Error saving vehicles: " + e.getMessage()); }
    }

    private static void saveViolations() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(VIOLATIONS_FILE))) {
            for (Violation v : DataStore.violations) pw.println(v.toString());
        } catch (IOException e) { System.out.println("Error saving violations: " + e.getMessage()); }
    }

    private static void saveOfficers() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(OFFICERS_FILE))) {
            for (Officer o : DataStore.officers) pw.println(o.toString());
        } catch (IOException e) { System.out.println("Error saving officers: " + e.getMessage()); }
    }

    private static void saveOwners() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(OWNERS_FILE))) {
            for (VehicleOwner o : DataStore.owners) pw.println(o.toString());
        } catch (IOException e) { System.out.println("Error saving owners: " + e.getMessage()); }
    }

    private static void loadVehicles() {
        File f = new File(VEHICLES_FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 4)
                    DataStore.vehicles.add(new Vehicle(p[0], p[1], p[2], p[3]));
            }
        } catch (IOException e) { System.out.println("Error loading vehicles."); }
    }

    private static void loadViolations() {
        File f = new File(VIOLATIONS_FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 8)
                    DataStore.violations.add(new Violation(
                        p[0], p[1], p[2], Double.parseDouble(p[3]), p[4], p[5], p[6], p[7]));
            }
        } catch (IOException e) { System.out.println("Error loading violations."); }
    }

    private static void loadOfficers() {
        File f = new File(OFFICERS_FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Format: OFFICER|name|phone|username|password|badge|station
                String[] p = line.split("\\|");
                if (p.length == 7)
                    DataStore.officers.add(new Officer(p[1], p[2], p[3], p[4], p[5], p[6]));
            }
        } catch (IOException e) { System.out.println("Error loading officers."); }
    }

    private static void loadOwners() {
        File f = new File(OWNERS_FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Format: OWNER|name|phone|username|password|vehicleNumber
                String[] p = line.split("\\|");
                if (p.length == 6)
                    DataStore.owners.add(new VehicleOwner(p[1], p[2], p[3], p[4], p[5]));
            }
        } catch (IOException e) { System.out.println("Error loading owners."); }
    }
}
