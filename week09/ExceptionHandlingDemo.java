package week09;

/** Handles common input and bounds errors while allowing the program to continue. */
public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        try {
            System.out.println(18 / 0);
        } catch (ArithmeticException error) {
            System.out.println("Division failed: " + error.getMessage());
        } finally {
            System.out.println("Division attempt finished.");
        }

        try {
            String[] towns = {"Nairobi", "Kisumu"};
            System.out.println(towns[3]);
        } catch (ArrayIndexOutOfBoundsException error) {
            System.out.println("That index is outside the array.");
        }

        try {
            int value = Integer.parseInt("not-a-number");
            System.out.println(value);
        } catch (NumberFormatException error) {
            System.out.println("Text could not be converted to an integer.");
        }
    }
}
