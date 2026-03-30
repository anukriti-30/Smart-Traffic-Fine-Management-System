import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Violation class - core entity of the system
public class Violation {
    private String violationID;
    private String vehicleNumber;
    private String violationType;
    private double fineAmount;
    private String location;
    private String dateTime;
    private String status; // PAID or UNPAID
    private String officerBadge;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public Violation(String vehicleNumber, String violationType,
                     double fineAmount, String location, String officerBadge) {
        this.violationID   = generateID();
        this.vehicleNumber = vehicleNumber.toUpperCase();
        this.violationType = violationType;
        this.fineAmount    = fineAmount;
        this.location      = location;
        this.officerBadge  = officerBadge;
        this.dateTime      = LocalDateTime.now().format(FORMATTER);
        this.status        = "UNPAID";
    }

    // Constructor used when loading from file
    public Violation(String violationID, String vehicleNumber, String violationType,
                     double fineAmount, String location, String officerBadge,
                     String dateTime, String status) {
        this.violationID   = violationID;
        this.vehicleNumber = vehicleNumber;
        this.violationType = violationType;
        this.fineAmount    = fineAmount;
        this.location      = location;
        this.officerBadge  = officerBadge;
        this.dateTime      = dateTime;
        this.status        = status;
    }

    private String generateID() {
        return "VIO" + System.currentTimeMillis() % 100000;
    }

    // Getters
    public String getViolationID()   { return violationID; }
    public String getVehicleNumber() { return vehicleNumber; }
    public String getViolationType() { return violationType; }
    public double getFineAmount()    { return fineAmount; }
    public String getLocation()      { return location; }
    public String getDateTime()      { return dateTime; }
    public String getStatus()        { return status; }
    public String getOfficerBadge()  { return officerBadge; }

    public void markAsPaid() { this.status = "PAID"; }

    public void display() {
        System.out.println("============================================");
        System.out.println("  Violation ID   : " + violationID);
        System.out.println("  Vehicle Number : " + vehicleNumber);
        System.out.println("  Violation Type : " + violationType);
        System.out.printf ("  Fine Amount    : Rs. %.2f%n", fineAmount);
        System.out.println("  Location       : " + location);
        System.out.println("  Date & Time    : " + dateTime);
        System.out.println("  Officer Badge  : " + officerBadge);
        System.out.println("  Status         : " + status);
        System.out.println("============================================");
    }

    @Override
    public String toString() {
        return violationID + "|" + vehicleNumber + "|" + violationType + "|" +
               fineAmount + "|" + location + "|" + officerBadge + "|" + dateTime + "|" + status;
    }
}