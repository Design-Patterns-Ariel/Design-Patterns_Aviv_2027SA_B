package Solid.ocp.good;

public class CreditCard implements PaymentMethod {
    public void pay(double amount) { System.out.println("Credit card: " + amount); }
}
