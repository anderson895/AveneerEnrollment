package enrollment.model;

/**
 * Admin user. INHERITANCE from User.
 * POLYMORPHISM: overrides welcomeMessage().
 */
public class Admin extends User {

    public Admin() { super(); }

    public Admin(int userId, String username, String password, String fullName) {
        super(userId, username, password, fullName);
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }

    @Override
    public String welcomeMessage() {
        return "Welcome Admin " + getFullName() + "! You have full access.";
    }
}
