package week07;

/** A bicycle has a wheel set and delegates rotation to that component. */
public class CompositionDemo {
    static class WheelSet {
        void rotate() { System.out.println("Both wheels are turning."); }
    }

    static class Bicycle {
        private final WheelSet wheels = new WheelSet();
        void ride() { System.out.println("Rider pushes the pedals."); wheels.rotate(); }
    }

    public static void main(String[] args) { new Bicycle().ride(); }
}
