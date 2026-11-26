package week05;

import java.util.Arrays;

/** Fixed-size arrays, indexes, enhanced loops, and length. */
public class ArrayBasics {
    public static void main(String[] args) {
        int[] marks = {84, 91, 76, 88, 95};
        String[] days = {"Monday", "Tuesday", "Wednesday"};
        System.out.println("Marks: " + Arrays.toString(marks));
        System.out.print("Read-only traversal: ");
        for (int mark : marks) System.out.print(mark + " ");
        System.out.println("\nIndexed day names:");
        for (int i = 0; i < days.length; i++) System.out.printf("%d: %s%n", i, days[i]);
        System.out.println("Number of marks: " + marks.length);
    }
}
