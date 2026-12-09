package Solid.exercise;

import java.util.List;
public record Order(String email, List<Product> products) {
    public Order { products = List.copyOf(products); }
    public double calculateTotal() {
        double total = 0;
        for (Product product : products) total += product.price();
        return total;
    }
}
