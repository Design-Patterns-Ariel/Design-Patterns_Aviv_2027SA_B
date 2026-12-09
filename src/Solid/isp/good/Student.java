package Solid.isp.good;

public record Student(String email) implements IEmailable {
    public String getEmail() { return email; }
}
