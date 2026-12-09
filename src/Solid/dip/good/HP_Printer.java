package Solid.dip.good;

public class HP_Printer implements ICanWrite {
    public void write(String str) { System.out.println("HP: " + str); }
}
