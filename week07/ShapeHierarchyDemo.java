package week07;

/** Subclasses specialize a shared area calculation. */
public class ShapeHierarchyDemo {
    static class Shape {
        private final String label;
        Shape(String label) { this.label = label; }
        double area() { return 0; }
        public String toString() { return label; }
    }

    static class Circle extends Shape {
        private final double radius;
        Circle(double radius) { super("Circle"); if (radius <= 0) throw new IllegalArgumentException("Radius must be positive"); this.radius = radius; }
        @Override double area() { return Math.PI * radius * radius; }
    }

    static class Rectangle extends Shape {
        private final double width, height;
        Rectangle(double width, double height) { super("Rectangle"); if (width <= 0 || height <= 0) throw new IllegalArgumentException("Dimensions must be positive"); this.width = width; this.height = height; }
        @Override double area() { return width * height; }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(3), new Rectangle(4, 6)};
        for (Shape shape : shapes) System.out.printf("%s area = %.2f%n", shape, shape.area());
    }
}
