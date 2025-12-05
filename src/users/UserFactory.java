package users;

public class UserFactory {
    
    public static User createUser(String username, String firstName, String lastName, String password,
                                  String email, String phoneNumber, String role) {
        if (role.equals("admin")) {
            return new Admin(username, firstName, lastName, password, email, phoneNumber, role);
        } else if (role.equals("ordinary")) {
            return new OrdinaryUser(username, firstName, lastName, password, email, phoneNumber, role);
        }
        throw new IllegalArgumentException("Invalid role: " + role);
    }
}
