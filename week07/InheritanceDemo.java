package week07;

/** A specialist inherits shared staff information and adds a new action. */
public class InheritanceDemo {
    static class StaffMember {
        private final String name;
        StaffMember(String name) { this.name = name; }
        void clockIn() { System.out.println(name + " has started work."); }
        String name() { return name; }
    }

    static class Librarian extends StaffMember {
        Librarian(String name) { super(name); }
        void catalogueBook(String title) { System.out.println(name() + " catalogues " + title + "."); }
    }

    public static void main(String[] args) {
        Librarian librarian = new Librarian("Asha");
        librarian.clockIn();
        librarian.catalogueBook("A River Between");
    }
}
