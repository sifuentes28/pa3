
public abstract class User {

    // Attributes
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private int id;

    // Constructor
    public User(String firstName, String lastName, String username, String password, int id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.id = id;
    }

    // Methods
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String nameIn) {
        this.firstName = nameIn;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String nameIn) {
        this.lastName = nameIn;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String usernameIn) {
        this.username = usernameIn;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String passwordIn) {
        this.password = passwordIn;
    }

    public int getId() {
        return id;
    }

    public void setId(int idIn) {
        this.id = idIn;
    }
}
