package Solid.srp;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Order order = new Order("student@example.test", List.of("Book"));
        System.out.println("SRP - before");
        var bad = new solid.srp.bad.OrderService();
        bad.processOrder(order);
        System.out.println("SRP - after");
        var repository = new solid.srp.good.OrderRepository();
        var good = new solid.srp.good.OrderService(repository, new solid.srp.good.EmailSender());
        good.processOrder(order);
        if (bad.savedCount() != 1 || repository.savedCount() != 1) throw new AssertionError();
        var oldUser = new solid.srp.bad.User();
        var newUser = new solid.srp.good.User();
        System.out.println("Email validation before: " + oldUser.setEmail(order.email()));
        System.out.println("Email validation after: " + newUser.setEmail(order.email()));
        System.out.println("Invalid email accepted: " + newUser.setEmail("invalid"));
        System.out.println("Password candidate valid: " + newUser.isValidPassword("Example1"));
        var stack = new solid.srp.good.Stack();
        stack.push(10);
        stack.push(20);
        System.out.println("Stack pop: " + stack.pop());
    }
}
