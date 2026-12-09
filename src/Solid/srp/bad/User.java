package Solid.srp.bad;

public class User {
    private String email;

    public boolean setEmail(String email) {
        if (!isValidEmail(email)) return false;
        this.email = email;
        return true;
    }

    public String getEmail() {
        return email;
    }

    public boolean isValidPassword(String candidate) {
        return candidate != null && candidate.length() >= 8
                && candidate.chars().anyMatch(Character::isDigit);
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+");
    }
}
