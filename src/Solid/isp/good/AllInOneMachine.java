package Solid.isp.good;

public class AllInOneMachine implements IPrinter, IScanner, IFax {
    public void print() { System.out.println("AllInOneMachine: print"); }
    public void scan() { System.out.println("AllInOneMachine: scan"); }
    public void fax() { System.out.println("AllInOneMachine: fax"); }
}
