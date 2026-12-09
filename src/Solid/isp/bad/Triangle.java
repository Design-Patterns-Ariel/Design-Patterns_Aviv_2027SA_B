package Solid.isp.bad;

public record Triangle(double base, double height) implements Shape {
    public double getArea() { return base * height / 2; }
    public double getVolume() { throw new UnsupportedOperationException("Triangle has no volume"); }
}
