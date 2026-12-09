package Solid.exercise.good;

import Solid.exercise.Order;
import java.util.ArrayList;
import java.util.List;
public class InMemoryOrderRepository implements OrderRepository {
    private final List<Order> orders = new ArrayList<>();
    public void save(Order order) { orders.add(order); }
    public List<Order> getOrders() { return List.copyOf(orders); }
}
