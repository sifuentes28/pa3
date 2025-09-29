
public abstract class User {

    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private int id;

    // ===== CONSTRUCTOR =====
    public User(String firstName, String lastName, String username, String password, int id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.id = id;
    }

    // ===== GETTERS & SETTERS =====
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // ===== LOGIN =====
    // Declare AuthenticationException so subclasses (Customer, EventAdmin, etc.) can throw it
    public boolean login(String username, String password) throws AuthenticationException {
        // Default implementation (subclasses override with real logic)
        return false;
    }

    // ===== FULL NAME HELPER =====
    public String getFullName() {
        return firstName + " " + lastName;
    }
}
