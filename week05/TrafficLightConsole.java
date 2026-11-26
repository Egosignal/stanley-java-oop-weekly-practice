package week05;

import java.util.Scanner;

/** Prints a traffic signal state for each second of a requested simulation. */
public class TrafficLightConsole {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Rush hour? (y/n): ");
            boolean rushHour = input.nextLine().trim().equalsIgnoreCase("y");
            int duration = readPositiveInt(input, "Seconds to simulate: ");
            int green = rushHour ? 40 : 25, amber = 4, red = 20;
            int cycle = green + amber + red;
            for (int second = 0; second < duration; second++) {
                int phase = second % cycle;
                String color = phase < green ? "GREEN" : phase < green + amber ? "AMBER" : "RED";
                int remaining = phase < green ? green - phase : phase < green + amber ? green + amber - phase : cycle - phase;
                System.out.printf("%3d sec  %-5s  %2d remaining%n", second + 1, color, remaining);
            }
            System.out.println("Complete cycles: " + duration / cycle);
        }
    }

    private static int readPositiveInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(input.nextLine().trim());
                if (value > 0) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a whole number greater than zero.");
        }
    }
}
