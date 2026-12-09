package Solid.srp.good;

import Solid.srp.Order;

public class EmailSender {
    public void sendConfirmation(Order order) {
        System.out.println("Email to " + order.email() + ": Order confirmed");
    }
}
