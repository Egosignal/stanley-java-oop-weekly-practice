package week08;

/** Runtime dispatch selects the behavior of each concrete class. */
public class PolymorphismDemo {
    static class Instrument { void play() { System.out.println("A note sounds."); } }
    static class Drum extends Instrument { @Override void play() { System.out.println("Boom!"); } }
    static class Flute extends Instrument { @Override void play() { System.out.println("Phoo!"); } }
    static class Guitar extends Instrument { @Override void play() { System.out.println("Strum!"); } }

    public static void main(String[] args) {
        Instrument[] band = {new Drum(), new Flute(), new Guitar()};
        for (Instrument instrument : band) instrument.play();
    }
}
