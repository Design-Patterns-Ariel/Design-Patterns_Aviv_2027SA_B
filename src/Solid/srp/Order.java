package Solid.srp;

public record Order(String email, java.util.List<String> items) {
    public Order {
        java.util.Objects.requireNonNull(email);
        items = java.util.List.copyOf(items);
    }
}
