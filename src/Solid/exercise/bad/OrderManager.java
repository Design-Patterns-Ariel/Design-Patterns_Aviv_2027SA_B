package Solid.exercise.bad;

import Solid.exercise.Order;
import Solid.exercise.Product;

public class OrderManager {
    public void processOrder(Order order, String paymentType) {
        double total = 0;
        for (Product product : order.products()) total += product.price();
        if ("Credit".equals(paymentType)) System.out.println("Credit: " + total);
        else if ("PayPal".equals(paymentType)) System.out.println("PayPal: " + total);
        else throw new IllegalArgumentException("Unsupported payment");
        new SqlDatabase().save(order);
        new EmailSender().send(order.email(), "Order completed");
        new PdfGenerator().generate(order);
    }
}
