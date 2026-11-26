package week06;

/** Compares uncontrolled public data with state protected by validation. */
public class EncapsulationDemo {
    static class UncheckedLearner {
        public String name;
        public int age;
    }

    static class Learner {
        private String name;
        private int age;

        Learner(String name, int age) { setName(name); setAge(age); }
        String getName() { return name; }
        int getAge() { return age; }
        void setName(String value) {
            if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException("Name is required");
            name = value.trim();
        }
        void setAge(int value) {
            if (value < 0 || value > 120) throw new IllegalArgumentException("Age must be 0 to 120");
            age = value;
        }
    }

    public static void main(String[] args) {
        UncheckedLearner unsafe = new UncheckedLearner();
        unsafe.name = "Mina";
        unsafe.age = -8;
        System.out.println("Public field accepted invalid age: " + unsafe.age);

        Learner learner = new Learner("Juma", 19);
        try { learner.setAge(-8); }
        catch (IllegalArgumentException error) { System.out.println(error.getMessage()); }
        System.out.println(learner.getName() + " remains " + learner.getAge());
    }
}
