package Solid.exercise.good;

import Solid.exercise.Order;
public class SqlOrderRepository implements OrderRepository {
    public void save(Order order) { System.out.println("SQL: saved " + order.email()); }
}
