package foundation;

import java.util.Scanner;

/** Uses a shared interface so different shapes can be handled polymorphically. */
public class ObjectOrientedAreaCalculator {
    interface Shape {
        String label();
        double area();
    }

    static final class Circle implements Shape {
        private final double radius;
        Circle(double radius) { if (radius <= 0) throw new IllegalArgumentException("Radius must be positive"); this.radius = radius; }
        public String label() { return "Circle"; }
        public double area() { return Math.PI * radius * radius; }
    }

    static final class Rectangle implements Shape {
        private final double width, height;
        Rectangle(double width, double height) { if (width <= 0 || height <= 0) throw new IllegalArgumentException("Dimensions must be positive"); this.width = width; this.height = height; }
        public String label() { return "Rectangle"; }
        public double area() { return width * height; }
    }

    static final class Triangle implements Shape {
        private final double base, height;
        Triangle(double base, double height) { if (base <= 0 || height <= 0) throw new IllegalArgumentException("Dimensions must be positive"); this.base = base; this.height = height; }
        public String label() { return "Triangle"; }
        public double area() { return base * height / 2.0; }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("1 Circle  2 Rectangle  3 Triangle");
            int choice = Integer.parseInt(input.nextLine().trim());
            Shape shape;
            switch (choice) {
                case 1: shape = new Circle(readPositive(input, "Radius: ")); break;
                case 2: shape = new Rectangle(readPositive(input, "Width: "), readPositive(input, "Height: ")); break;
                case 3: shape = new Triangle(readPositive(input, "Base: "), readPositive(input, "Height: ")); break;
                default: System.out.println("Choose 1, 2, or 3."); return;
            }
            System.out.printf("%s area: %.2f%n", shape.label(), shape.area());
        }
    }

    private static double readPositive(Scanner input, String prompt) {
        System.out.print(prompt);
        double value = Double.parseDouble(input.nextLine().trim());
        if (!Double.isFinite(value) || value <= 0) throw new IllegalArgumentException("Enter a positive number");
        return value;
    }
}
