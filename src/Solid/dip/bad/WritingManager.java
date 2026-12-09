package Solid.dip.bad;

public class WritingManager {
    private final HP_Printer printer;
    public WritingManager(HP_Printer printer) { this.printer = printer; }
    public void doWriting(String str) { printer.print(str); }
}
