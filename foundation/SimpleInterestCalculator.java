package foundation;

import java.util.Scanner;

/** Calculates simple interest with basic input validation. */
public class SimpleInterestCalculator {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double principal = readPositive(input, "Principal amount: ");
            double annualRate = readPositive(input, "Annual rate (%): ");
            double years = readPositive(input, "Time in years: ");

            double interest = principal * annualRate * years / 100.0;
            System.out.printf("Interest earned: KSh %.2f%n", interest);
            System.out.printf("Final amount:    KSh %.2f%n", principal + interest);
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
