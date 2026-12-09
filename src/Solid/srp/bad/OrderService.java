package Solid.srp.bad;

import Solid.srp.Order;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private final List<Order> database = new ArrayList<>();

    public void processOrder(Order order) {
        if (order.items().isEmpty()) {
            throw new IllegalArgumentException("Empty order");
        }
        database.add(order);
        System.out.println("Database: saved order for " + order.email());
        System.out.println("Email to " + order.email() + ": Order confirmed");
    }

    public int savedCount() {
        return database.size();
    }
}
