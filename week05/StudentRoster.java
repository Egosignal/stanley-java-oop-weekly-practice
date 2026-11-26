package week05;

import java.util.ArrayList;

/** Stores learner records and computes average, top mark, and name lookup. */
public class StudentRoster {
    static final class Student {
        private final String name;
        private final double mark;

        Student(String name, double mark) {
            if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name is required");
            if (mark < 0 || mark > 100) throw new IllegalArgumentException("Mark must be 0 to 100");
            this.name = name.trim();
            this.mark = mark;
        }
        String name() { return name; }
        double mark() { return mark; }
        public String toString() { return name + " - " + mark + "%"; }
    }

    public static void main(String[] args) {
        ArrayList<Student> roster = new ArrayList<>();
        roster.add(new Student("Nia", 82));
        roster.add(new Student("Sam", 94));
        roster.add(new Student("Tariq", 77));
        System.out.println(roster);
        System.out.printf("Mean: %.1f%%%n", average(roster));
        System.out.println("Highest: " + highest(roster));
        System.out.println("Search: " + find(roster, "Nia"));
    }

    static double average(ArrayList<Student> students) {
        if (students.isEmpty()) return 0;
        double total = 0;
        for (Student student : students) total += student.mark();
        return total / students.size();
    }

    static Student highest(ArrayList<Student> students) {
        if (students.isEmpty()) return null;
        Student best = students.get(0);
        for (Student student : students) if (student.mark() > best.mark()) best = student;
        return best;
    }

    static Student find(ArrayList<Student> students, String name) {
        for (Student student : students) if (student.name().equalsIgnoreCase(name)) return student;
        return null;
    }
}
