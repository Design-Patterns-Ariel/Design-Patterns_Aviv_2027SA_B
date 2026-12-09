package Solid.isp.good;

public class OfficeJet implements IPrinter, IScanner {
    public void print() { System.out.println("OfficeJet: print"); }
    public void scan() { System.out.println("OfficeJet: scan"); }
}
