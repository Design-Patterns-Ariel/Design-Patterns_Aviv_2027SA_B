package Solid.isp;

import solid.isp.good.IPrinter;

public class Main {
    private static void printDocument(IPrinter printer) { printer.print(); }

    public static void main(String[] args) {
        System.out.println("ISP - before");
        var oldPrinter = new solid.isp.bad.SimplePrinter();
        oldPrinter.print();
        try {
            oldPrinter.scan();
            throw new AssertionError("Expected unsupported scan");
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }
        var oldTriangle = new solid.isp.bad.Triangle(4, 3);
        try {
            oldTriangle.getVolume();
            throw new AssertionError("Expected unsupported volume");
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }
        var oldContact = new solid.isp.bad.Contact("Dana", "dana@example.test", "Campus", "0500000000");
        new solid.isp.bad.Emailer().sendMsg(oldContact, "Hello");
        new solid.isp.bad.Dialler().makeCall(oldContact);
        System.out.println("ISP - after");
        printDocument(new solid.isp.good.SimplePrinter());
        var office = new solid.isp.good.OfficeJet();
        printDocument(office);
        office.scan();
        var allInOne = new solid.isp.good.AllInOneMachine();
        printDocument(allInOne);
        allInOne.scan();
        allInOne.fax();
        var triangle = new solid.isp.good.Triangle(4, 3);
        var cube = new solid.isp.good.Cube(3);
        System.out.println("Triangle area: " + triangle.getArea());
        System.out.println("Cube surface area: " + cube.getArea() + ", volume: " + cube.getVolume());
        if (triangle.getArea() != 6 || cube.getVolume() != 27) throw new AssertionError();
        var contact = new solid.isp.good.Contact("Dana", "dana@example.test", "Campus", "0500000000");
        var emailer = new solid.isp.good.Emailer();
        emailer.sendMsg(contact, "Hello");
        emailer.sendMsg(new solid.isp.good.Student("student@example.test"), "Hello student");
        new solid.isp.good.Dialler().makeCall(contact);
    }
}
