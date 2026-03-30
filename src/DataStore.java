
import java.util.ArrayList;

// Central data store - holds all system data in memory
public class DataStore {
    public static ArrayList<Vehicle>   vehicles   = new ArrayList<>();
    public static ArrayList<Violation> violations = new ArrayList<>();
    public static ArrayList<Officer>   officers   = new ArrayList<>();
    public static ArrayList<VehicleOwner> owners  = new ArrayList<>();

    // Default admin credentials
    public static final String ADMIN_USERNAME = "admin";
    public static final String ADMIN_PASSWORD = "admin123";

    // Helper: find vehicle by number
    public static Vehicle findVehicle(String vehicleNumber) {
        for (Vehicle v : vehicles) {
            if (v.getVehicleNumber().equalsIgnoreCase(vehicleNumber)) return v;
        }
        return null;
    }

    // Helper: find officer by credentials
    public static Officer findOfficer(String username, String password) {
        for (Officer o : officers) {
            if (o.authenticate(username, password)) return o;
        }
        return null;
    }

    // Helper: find owner by credentials
    public static VehicleOwner findOwner(String username, String password) {
        for (VehicleOwner o : owners) {
            if (o.authenticate(username, password)) return o;
        }
        return null;
    }

    // Helper: find violation by ID
    public static Violation findViolation(String violationID) {
        for (Violation v : violations) {
            if (v.getViolationID().equalsIgnoreCase(violationID)) return v;
        }
        return null;
    }

    // Helper: get all violations for a vehicle
    public static ArrayList<Violation> getViolationsForVehicle(String vehicleNumber) {
        ArrayList<Violation> result = new ArrayList<>();
        for (Violation v : violations) {
            if (v.getVehicleNumber().equalsIgnoreCase(vehicleNumber)) result.add(v);
        }
        return result;
    }
}