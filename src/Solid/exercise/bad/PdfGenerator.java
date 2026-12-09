package Solid.exercise.bad;

import Solid.exercise.Order;
public class PdfGenerator {
    public void generate(Order order) { System.out.println("PDF: generated for " + order.email()); }
}
