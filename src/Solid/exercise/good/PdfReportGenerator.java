package Solid.exercise.good;

import Solid.exercise.Order;
public class PdfReportGenerator implements ReportGenerator {
    public void generate(Order order) { System.out.println("PDF: generated for " + order.email()); }
}
