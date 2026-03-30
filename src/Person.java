// Abstract parent class - demonstrates Abstraction & Inheritance
public abstract class Person {
    protected String name;
    protected String phone;
    protected String username;
    protected String password;

    public Person(String name, String phone, String username, String password) {
        this.name = name;
        this.phone = phone;
        this.username = username;
        this.password = password;
    }

    public String getName()     { return name; }
    public String getPhone()    { return phone; }
    public String getUsername() { return username; }

    public boolean authenticate(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    // Abstract method - overridden in each subclass (Polymorphism)
    public abstract String getRole();

    @Override
    public String toString() {
        return name + "|" + phone + "|" + username + "|" + password;
    }
}