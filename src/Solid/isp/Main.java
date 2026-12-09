package Solid.isp;

import Solid.isp.good.IPrinter;

public class Main {
    private static void printDocument(IPrinter printer) { printer.print(); }

    public static void main(String[] args) {
        System.out.println("ISP - before");
        var oldPrinter = new Solid.isp.bad.SimplePrinter();
        oldPrinter.print();
        try {
            oldPrinter.scan();
            throw new AssertionError("Expected unsupported scan");
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }
        var oldTriangle = new Solid.isp.bad.Triangle(4, 3);
        try {
            oldTriangle.getVolume();
            throw new AssertionError("Expected unsupported volume");
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }
        var oldContact = new Solid.isp.bad.Contact("Dana", "dana@example.test", "Campus", "0500000000");
        new Solid.isp.bad.Emailer().sendMsg(oldContact, "Hello");
        new Solid.isp.bad.Dialler().makeCall(oldContact);
        System.out.println("ISP - after");
        printDocument(new Solid.isp.good.SimplePrinter());
        var office = new Solid.isp.good.OfficeJet();
        printDocument(office);
        office.scan();
        var allInOne = new Solid.isp.good.AllInOneMachine();
        printDocument(allInOne);
        allInOne.scan();
        allInOne.fax();
        var triangle = new Solid.isp.good.Triangle(4, 3);
        var cube = new Solid.isp.good.Cube(3);
        System.out.println("Triangle area: " + triangle.getArea());
        System.out.println("Cube surface area: " + cube.getArea() + ", volume: " + cube.getVolume());
        if (triangle.getArea() != 6 || cube.getVolume() != 27) throw new AssertionError();
        var contact = new Solid.isp.good.Contact("Dana", "dana@example.test", "Campus", "0500000000");
        var emailer = new Solid.isp.good.Emailer();
        emailer.sendMsg(contact, "Hello");
        emailer.sendMsg(new Solid.isp.good.Student("student@example.test"), "Hello student");
        new Solid.isp.good.Dialler().makeCall(contact);
    }
}
