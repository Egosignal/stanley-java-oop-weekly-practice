package week05;

import java.util.ArrayList;
import java.util.Collections;

/** Adds, edits, removes, searches, and sorts a resizable list. */
public class ArrayListBasics {
    public static void main(String[] args) {
        ArrayList<String> members = new ArrayList<>();
        members.add("Amina");
        members.add("Brian");
        members.add(1, "Chao");
        members.set(0, "Amina W.");
        System.out.println("Members: " + members);
        System.out.println("At 1: " + members.get(1));
        System.out.println("Contains Brian: " + members.contains("Brian"));
        members.remove("Brian");
        Collections.sort(members);
        System.out.println("Sorted, size=" + members.size() + ": " + members);
    }
}
