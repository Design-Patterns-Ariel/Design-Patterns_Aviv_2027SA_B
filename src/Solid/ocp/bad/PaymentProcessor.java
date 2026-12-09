package Solid.ocp.bad;

public class PaymentProcessor {
    public void process(String type, double amount) {
        if ("PayPal".equals(type)) System.out.println("PayPal: " + amount);
        else if ("Credit".equals(type)) System.out.println("Credit card: " + amount);
        else throw new IllegalArgumentException("Unsupported payment: " + type);
    }
}
