package Solid.srp.good;

import Solid.srp.Order;
import java.util.ArrayList;
import java.util.List;

public class OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.add(order);
        System.out.println("Database: saved order for " + order.email());
    }

    public int savedCount() {
        return orders.size();
    }
}
