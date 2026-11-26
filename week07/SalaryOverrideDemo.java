package week07;

/** Shows overriding and reusing a parent's calculation with super. */
public class SalaryOverrideDemo {
    static class Employee {
        private final String name;
        private final double monthlyPay;
        Employee(String name, double monthlyPay) { this.name = name; this.monthlyPay = monthlyPay; }
        double annualPay() { return monthlyPay * 12; }
        String name() { return name; }
    }

    static class Supervisor extends Employee {
        private final double annualBonus;
        Supervisor(String name, double monthlyPay, double annualBonus) { super(name, monthlyPay); this.annualBonus = annualBonus; }
        @Override double annualPay() { return super.annualPay() + annualBonus; }
    }

    public static void main(String[] args) {
        Employee assistant = new Employee("Nuru", 42000);
        Employee supervisor = new Supervisor("Kito", 70000, 90000);
        System.out.printf("%s annual pay: KSh %.2f%n", assistant.name(), assistant.annualPay());
        System.out.printf("%s annual pay: KSh %.2f%n", supervisor.name(), supervisor.annualPay());
    }
}
