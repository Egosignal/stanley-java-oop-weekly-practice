package week08;

/** An abstract shape defines a contract and shared display behavior. */
public class AbstractShapeDemo {
    abstract static class MeasurableShape {
        private final String name;
        MeasurableShape(String name) { this.name = name; }
        abstract double area();
        void printArea() { System.out.printf("%s area: %.2f%n", name, area()); }
    }

    static class Disk extends MeasurableShape {
        private final double radius;
        Disk(double radius) { super("Disk"); if (radius <= 0) throw new IllegalArgumentException("Radius must be positive"); this.radius = radius; }
        @Override double area() { return Math.PI * radius * radius; }
    }

    static class Box extends MeasurableShape {
        private final double width, height;
        Box(double width, double height) { super("Box"); if (width <= 0 || height <= 0) throw new IllegalArgumentException("Dimensions must be positive"); this.width = width; this.height = height; }
        @Override double area() { return width * height; }
    }

    public static void main(String[] args) {
        MeasurableShape[] items = {new Disk(2.5), new Box(3, 7)};
        for (MeasurableShape item : items) item.printArea();
    }
}
