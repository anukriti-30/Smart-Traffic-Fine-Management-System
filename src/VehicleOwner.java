// VehicleOwner class - Child of Person
public class VehicleOwner extends Person {
    private String vehicleNumber;

    public VehicleOwner(String name, String phone, String username, String password,
                        String vehicleNumber) {
        super(name, phone, username, password);
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleNumber() { return vehicleNumber; }

    @Override
    public String getRole() { return "OWNER"; }

    @Override
    public String toString() {
        return "OWNER|" + super.toString() + "|" + vehicleNumber;
    }
}