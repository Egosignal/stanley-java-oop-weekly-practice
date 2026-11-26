package foundation;

import java.util.Scanner;

/** Area calculations using methods and primitive data only. */
public class ProceduralAreaCalculator {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("1 Circle  2 Rectangle  3 Triangle");
            int choice = readInt(input, "Choose a shape: ");
            switch (choice) {
                case 1: {
                    double radius = readPositive(input, "Radius: ");
                    System.out.printf("Area: %.2f%n", Math.PI * radius * radius);
                    break;
                }
                case 2: {
                    double width = readPositive(input, "Width: ");
                    double height = readPositive(input, "Height: ");
                    System.out.printf("Area: %.2f%n", width * height);
                    break;
                }
                case 3: {
                    double base = readPositive(input, "Base: ");
                    double height = readPositive(input, "Height: ");
                    System.out.printf("Area: %.2f%n", base * height / 2.0);
                    break;
                }
                default: System.out.println("Choose 1, 2, or 3.");
            }
        }
    }

    private static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(input.nextLine().trim()); }
            catch (NumberFormatException ignored) { System.out.println("Enter a whole number."); }
        }
    }

    private static double readPositive(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(input.nextLine().trim());
                if (Double.isFinite(value) && value > 0) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a positive number.");
        }
    }
}
