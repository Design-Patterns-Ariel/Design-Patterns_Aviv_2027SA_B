package Solid.ocp.good;

public class PaymentProcessor {
    public void process(PaymentMethod method, double amount) { method.pay(amount); }
}
