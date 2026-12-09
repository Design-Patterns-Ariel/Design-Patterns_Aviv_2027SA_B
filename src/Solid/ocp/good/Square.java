package Solid.ocp.good;

public class Square implements Shape {
    private final double length;
    public Square(double length) { this.length = length; }
    public double getLength() { return length; }
    public double getArea() { return length * length; }
}
