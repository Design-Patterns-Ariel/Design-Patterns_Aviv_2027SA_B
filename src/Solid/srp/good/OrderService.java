package Solid.srp.good;

import Solid.srp.Order;

public class OrderService {
    private final OrderRepository repository;
    private final EmailSender emailSender;

    public OrderService(OrderRepository repository, EmailSender emailSender) {
        this.repository = repository;
        this.emailSender = emailSender;
    }

    public void processOrder(Order order) {
        if (order.items().isEmpty()) {
            throw new IllegalArgumentException("Empty order");
        }
        repository.save(order);
        emailSender.sendConfirmation(order);
    }
}
