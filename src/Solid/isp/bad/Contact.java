package Solid.isp.bad;

public record Contact(String name, String email, String address, String telephone) {
    public String getEmail() { return email; }
    public String getTelephone() { return telephone; }
}
