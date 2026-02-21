package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Demonstrating Liskov Substitution Principle");
        System.out.println("===========================================");

        // Part 1: Violation
        System.out.println("PART 1: LSP VIOLATION");
        System.out.println("---------------------");

        // Test with Rectangle
        Rectangle rectangle = new Rectangle(5, 10);
        System.out.println("Rectangle:");
        System.out.println("Initial: width=" + rectangle.getWidth() + ", height=" + rectangle.getHeight() + ", area=" + rectangle.getArea());

        testRectangle(rectangle);
        System.out.println("After test: width=" + rectangle.getWidth() + ", height=" + rectangle.getHeight() + ", area=" + rectangle.getArea());
        System.out.println();

        // Test with Square (violates LSP)
        Rectangle square = new Square(5);
        System.out.println("Square (treated as Rectangle):");
        System.out.println("Initial: width=" + square.getWidth() + ", height=" + square.getHeight() + ", area=" + square.getArea());

        testRectangle(square);
        System.out.println("After test: width=" + square.getWidth() + ", height=" + square.getHeight() + ", area=" + square.getArea());
        System.out.println("Expected area: 20, Actual area: " + square.getArea());
        System.out.println("VIOLATION: The behavior is unexpected because Square constrains width and height to be equal!");
        System.out.println();

        // Part 2: Correct Implementation
        System.out.println("PART 2: LSP COMPLIANT DESIGN");
        System.out.println("----------------------------");

        ProperRectangle properRect = new ProperRectangle(5, 10);
        ProperSquare properSquare = new ProperSquare(5);

        System.out.println("ProperRectangle: area = " + properRect.getArea());
        System.out.println("ProperSquare: area = " + properSquare.getArea());

        // Both can be used as Shape
        Shape[] shapes = {properRect, properSquare};
        for (Shape shape : shapes) {
            System.out.println("Shape area: " + shape.getArea());
        }
        System.out.println("COMPLIANT: Both shapes work correctly through the Shape interface.");
    }

    // This method expects any Rectangle to behave correctly
    public static void testRectangle(Rectangle rect) {
        rect.setWidth(4);
        rect.setHeight(5);
        // For a proper Rectangle, area should be 4 * 5 = 20
    }
}