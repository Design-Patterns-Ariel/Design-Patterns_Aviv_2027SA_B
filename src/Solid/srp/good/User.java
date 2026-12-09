package Solid.srp.good;

public class User {
    private String email;
    private final UserFieldValidator validator = new UserFieldValidator();

    public boolean setEmail(String email) {
        if (!validator.isValidEmail(email)) return false;
        this.email = email;
        return true;
    }

    public String getEmail() {
        return email;
    }

    public boolean isValidPassword(String candidate) {
        return validator.isValidPassword(candidate);
    }
}
