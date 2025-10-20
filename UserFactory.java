
public class UserFactory {

    public static User createUser(String role, String firstName, String lastName,
            String username, String password, int id,
            Double balance, Integer tickets, Boolean membership)
            throws InvalidUserTypeException {

        switch (role.toLowerCase()) {
            case "customer":
                return new Customer(firstName, lastName, username, password,
                        id, balance, tickets, membership);
            case "eventadmin":
                return new EventAdmin(firstName, lastName, username, password, id);
            default:
                throw new InvalidUserTypeException("Invalid user role: " + role);
        }
    }
}
