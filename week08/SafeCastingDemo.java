package week08;

/** Upcasts several vehicles and checks their type before using subclass behavior. */
public class SafeCastingDemo {
    static class Vehicle { }
    static class Van extends Vehicle { void openCargoDoor() { System.out.println("Cargo door opened."); } }
    static class Scooter extends Vehicle { void foldStand() { System.out.println("Stand folded."); } }

    public static void main(String[] args) {
        Vehicle[] vehicles = {new Van(), new Scooter()};
        for (Vehicle vehicle : vehicles) {
            if (vehicle instanceof Van) ((Van) vehicle).openCargoDoor();
            else if (vehicle instanceof Scooter) ((Scooter) vehicle).foldStand();
        }
    }
}
