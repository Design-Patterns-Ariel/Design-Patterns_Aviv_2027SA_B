package Solid.exercise;

import java.util.List;
import solid.exercise.good.*;

public class Main {
    public static void main(String[] args) {
        Order order = new Order("student@example.test", List.of(new Product("Book", 40), new Product("Pen", 10)));
        System.out.println("Exercise - before");
        new solid.exercise.bad.OrderManager().processOrder(order, "Credit");
        System.out.println("Exercise - after");
        var manager = new OrderManager(new ApplePay(), new SqlOrderRepository(), new EmailNotifier(), new PdfReportGenerator());
        manager.processOrder(order);
        var memory = new InMemoryOrderRepository();
        double[] paid = {0};
        var testManager = new OrderManager(amount -> paid[0] = amount, memory, (email, message) -> {}, saved -> {});
        testManager.processOrder(order);
        if (paid[0] != 50 || !memory.getOrders().equals(List.of(order))) throw new AssertionError();
        System.out.println("Exercise test passed");
    }
}
