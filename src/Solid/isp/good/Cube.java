package Solid.isp.good;

public record Cube(double side) implements SolidShape {
    public double getArea() { return 6 * side * side; }
    public double getVolume() { return side * side * side; }
}
