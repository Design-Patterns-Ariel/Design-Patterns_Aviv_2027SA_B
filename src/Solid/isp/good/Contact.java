package Solid.isp.good;

public record Contact(String name, String email, String address, String telephone) implements IEmailable, IDialable {
    public String getEmail() { return email; }
    public String getTelephone() { return telephone; }
}
