package Solid.srp.good;

public class UserFieldValidator {
    public boolean isValidEmail(String email) {
        return email != null && email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+");
    }

    public boolean isValidPassword(String candidate) {
        return candidate != null && candidate.length() >= 8
                && candidate.chars().anyMatch(Character::isDigit);
    }
}
