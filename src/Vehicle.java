// Vehicle class - Encapsulation demonstrated
public class Vehicle {
    private String vehicleNumber;
    private String ownerName;
    private String ownerPhone;
    private String vehicleType; // Car, Bike, Truck, Bus

    public Vehicle(String vehicleNumber, String ownerName, String ownerPhone, String vehicleType) {
        this.vehicleNumber = vehicleNumber.toUpperCase();
        this.ownerName = ownerName;
        this.ownerPhone = ownerPhone;
        this.vehicleType = vehicleType;
    }

    // Getters - Encapsulation
    public String getVehicleNumber() { return vehicleNumber; }
    public String getOwnerName()     { return ownerName; }
    public String getOwnerPhone()    { return ownerPhone; }
    public String getVehicleType()   { return vehicleType; }

    public void display() {
        System.out.println("------------------------------");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Owner Name     : " + ownerName);
        System.out.println("Owner Phone    : " + ownerPhone);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("------------------------------");
    }

    @Override
    public String toString() {
        return vehicleNumber + "|" + ownerName + "|" + ownerPhone + "|" + vehicleType;
    }
}