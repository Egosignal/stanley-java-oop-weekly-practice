package week09;

/** Contrasts shared state/behavior in a base class with an interface capability. */
public class InterfaceVsAbstractDemo {
    interface Rechargeable { void recharge(); }

    abstract static class Appliance {
        private final String name;
        Appliance(String name) { this.name = name; }
        String name() { return name; }
        void switchOff() { System.out.println(name + " is switched off."); }
        abstract void operate();
    }

    static class Vacuum extends Appliance implements Rechargeable {
        Vacuum(String name) { super(name); }
        @Override void operate() { System.out.println(name() + " is cleaning."); }
        @Override public void recharge() { System.out.println(name() + " is charging."); }
    }

    public static void main(String[] args) {
        Vacuum vacuum = new Vacuum("HomeVac");
        vacuum.operate();
        vacuum.recharge();
        vacuum.switchOff();
    }
}
