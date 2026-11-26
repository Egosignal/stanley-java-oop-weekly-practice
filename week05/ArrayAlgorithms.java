package week05;

import java.util.Arrays;

/** Search, extrema, reversal, and sorting on an integer array. */
public class ArrayAlgorithms {
    public static void main(String[] args) {
        int[] values = {31, 8, 54, 17, 42, 6};
        System.out.println("Starting values: " + Arrays.toString(values));
        System.out.println("Smallest: " + minimum(values));
        System.out.println("Find 17 at: " + indexOf(values, 17));
        reverse(values);
        System.out.println("Reversed: " + Arrays.toString(values));
        Arrays.sort(values);
        System.out.println("Ascending: " + Arrays.toString(values));
    }

    static int indexOf(int[] values, int target) {
        for (int i = 0; i < values.length; i++) if (values[i] == target) return i;
        return -1;
    }

    static int minimum(int[] values) {
        if (values.length == 0) throw new IllegalArgumentException("Array cannot be empty");
        int answer = values[0];
        for (int value : values) if (value < answer) answer = value;
        return answer;
    }

    static void reverse(int[] values) {
        for (int left = 0, right = values.length - 1; left < right; left++, right--) {
            int saved = values[left];
            values[left] = values[right];
            values[right] = saved;
        }
    }
}
