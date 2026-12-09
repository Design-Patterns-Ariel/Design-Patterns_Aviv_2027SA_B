package Solid.dip;

public class Main {
    public static void main(String[] args) {
        Data report = new Data("Annual report");
        System.out.println("DIP - before");
        new Solid.dip.bad.ReportService().createReport(report);
        new Solid.dip.bad.WritingManager(new Solid.dip.bad.HP_Printer()).doWriting("Hello");
        System.out.println("DIP - after");
        new Solid.dip.good.ReportService(new Solid.dip.good.SqlRepository()).createReport(report);
        new Solid.dip.good.ReportService(new Solid.dip.good.FileRepository()).createReport(report);
        new Solid.dip.good.WritingManager(new Solid.dip.good.HP_Printer()).doWriting("Hello HP");
        new Solid.dip.good.WritingManager(new Solid.dip.good.Scodix_Printer()).doWriting("Hello Scodix");
        new Solid.dip.good.WritingManager(new Solid.dip.good.ConsoleWriter()).doWriting("Hello console");
        var fake = new Solid.dip.good.FakeWriter();
        new Solid.dip.good.WritingManager(fake).doWriting("Hello");
        if (!"Hello".equals(fake.getLastMessage())) throw new AssertionError("FakeWriter test failed");
        System.out.println("FakeWriter test passed");
    }
}
