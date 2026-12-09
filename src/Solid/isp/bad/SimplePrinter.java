package Solid.isp.bad;

public class SimplePrinter implements IMachine {
    public void print() { System.out.println("Printing"); }
    public void scan() { throw new UnsupportedOperationException("Scan not supported"); }
    public void fax() { throw new UnsupportedOperationException("Fax not supported"); }
}
