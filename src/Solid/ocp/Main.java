package Solid.ocp;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        var oldCalculator = new solid.ocp.bad.SumCalculator();
        System.out.println("OCP - before: " + oldCalculator.getSum(List.of(new solid.ocp.bad.Square(3), new solid.ocp.bad.Circle(2))));
        try {
            oldCalculator.getSum(List.of(new solid.ocp.bad.Triangle(4, 3)));
            throw new AssertionError("Expected unsupported shape");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        var calculator = new solid.ocp.good.SumCalculator();
        double total = calculator.getSum(List.of(new solid.ocp.good.Square(3), new solid.ocp.good.Circle(2), new solid.ocp.good.Triangle(4, 3)));
        System.out.println("OCP - after: " + total);
        if (Math.abs(total - (15 + 4 * Math.PI)) > 1e-9) throw new AssertionError();
        var oldProcessor = new solid.ocp.bad.PaymentProcessor();
        oldProcessor.process("PayPal", 100);
        try {
            oldProcessor.process("ApplePay", 100);
            throw new AssertionError("Expected unsupported payment");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        var processor = new solid.ocp.good.PaymentProcessor();
        processor.process(new solid.ocp.good.PayPal(), 100);
        processor.process(new solid.ocp.good.CreditCard(), 100);
        processor.process(new solid.ocp.good.ApplePay(), 100);
    }
}
