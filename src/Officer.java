// Officer class - Child of Person
public class Officer extends Person {
    private String badgeNumber;
    private String station;

    public Officer(String name, String phone, String username, String password,
                   String badgeNumber, String station) {
        super(name, phone, username, password);
        this.badgeNumber = badgeNumber;
        this.station = station;
    }

    public String getBadgeNumber() { return badgeNumber; }
    public String getStation()     { return station; }

    @Override
    public String getRole() { return "OFFICER"; }

    @Override
    public String toString() {
        return "OFFICER|" + super.toString() + "|" + badgeNumber + "|" + station;
    }
}