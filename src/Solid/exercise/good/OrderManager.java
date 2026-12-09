package Solid.exercise.good;

import Solid.exercise.Order;

public class OrderManager {
    private final PaymentMethod payment;
    private final OrderRepository repository;
    private final Notifier notifier;
    private final ReportGenerator reportGenerator;

    public OrderManager(PaymentMethod payment, OrderRepository repository, Notifier notifier, ReportGenerator reportGenerator) {
        this.payment = payment;
        this.repository = repository;
        this.notifier = notifier;
        this.reportGenerator = reportGenerator;
    }

    public void processOrder(Order order) {
        double total = order.calculateTotal();
        payment.pay(total);
        repository.save(order);
        notifier.send(order.email(), "Order completed");
        reportGenerator.generate(order);
    }
}
