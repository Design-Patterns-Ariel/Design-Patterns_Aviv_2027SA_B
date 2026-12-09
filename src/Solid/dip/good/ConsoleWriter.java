package Solid.dip.good;

public class ConsoleWriter implements ICanWrite {
    public void write(String str) { System.out.println("Console: " + str); }
}
