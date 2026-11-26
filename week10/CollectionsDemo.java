package week10;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/** Demonstrates list, set, and map behavior with small class data. */
public class CollectionsDemo {
    public static void main(String[] args) {
        ArrayList<String> queue = new ArrayList<>();
        queue.add("Musa"); queue.add("Leah"); queue.add("Musa");
        System.out.println("Ordered list with repeats: " + queue);

        HashSet<String> uniqueNames = new HashSet<>(queue);
        System.out.println("Unique names: " + uniqueNames);

        Map<String, Integer> marks = new HashMap<>();
        marks.put("ST-04", 72); marks.put("ST-09", 88); marks.put("ST-04", 79);
        for (Map.Entry<String, Integer> entry : marks.entrySet())
            System.out.println(entry.getKey() + " => " + entry.getValue());
    }
}
