// Admin class - Child of Person
public class Admin extends Person {

    public Admin(String name, String phone, String username, String password) {
        super(name, phone, username, password);
    }

    @Override
    public String getRole() { return "ADMIN"; }

    @Override
    public String toString() {
        return "ADMIN|" + super.toString();
    }
}