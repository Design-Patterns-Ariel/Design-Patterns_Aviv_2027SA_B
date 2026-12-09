package Solid.dip;

public class Main {
    public static void main(String[] args) {
        Data report = new Data("Annual report");
        System.out.println("DIP - before");
        new solid.dip.bad.ReportService().createReport(report);
        new solid.dip.bad.WritingManager(new solid.dip.bad.HP_Printer()).doWriting("Hello");
        System.out.println("DIP - after");
        new solid.dip.good.ReportService(new solid.dip.good.SqlRepository()).createReport(report);
        new solid.dip.good.ReportService(new solid.dip.good.FileRepository()).createReport(report);
        new solid.dip.good.WritingManager(new solid.dip.good.HP_Printer()).doWriting("Hello HP");
        new solid.dip.good.WritingManager(new solid.dip.good.Scodix_Printer()).doWriting("Hello Scodix");
        new solid.dip.good.WritingManager(new solid.dip.good.ConsoleWriter()).doWriting("Hello console");
        var fake = new solid.dip.good.FakeWriter();
        new solid.dip.good.WritingManager(fake).doWriting("Hello");
        if (!"Hello".equals(fake.getLastMessage())) throw new AssertionError("FakeWriter test failed");
        System.out.println("FakeWriter test passed");
    }
}
