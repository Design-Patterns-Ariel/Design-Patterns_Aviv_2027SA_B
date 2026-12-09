package Solid.lsp;

import solid.lsp.good.Shape;
import solid.lsp.good.Flyable;

public class Main {
    private static int resize(solid.lsp.bad.Rectangle r) {
        r.setWidth(5);
        r.setHeight(4);
        return r.getArea();
    }

    private static void printArea(Shape shape) { System.out.println("Area: " + shape.getArea()); }
    private static void makeFly(Flyable bird) { bird.fly(); }

    public static void main(String[] args) {
        int rectangle = resize(new solid.lsp.bad.Rectangle(2, 2));
        int square = resize(new solid.lsp.bad.Square(2));
        System.out.println("LSP - before: expected 20, Rectangle = " + rectangle + ", Square = " + square);
        if (rectangle != 20 || square != 16) throw new AssertionError();
        solid.lsp.bad.Bird bird = new solid.lsp.bad.Penguin();
        try {
            bird.fly();
            throw new AssertionError("Expected unsupported flight");
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("LSP - after");
        printArea(new solid.lsp.good.Rectangle(5, 4));
        printArea(new solid.lsp.good.Square(4));
        makeFly(new solid.lsp.good.Eagle());
        solid.lsp.good.Bird penguin = new solid.lsp.good.Penguin();
        System.out.println("Non-flying bird: " + penguin.getClass().getSimpleName());
    }
}
