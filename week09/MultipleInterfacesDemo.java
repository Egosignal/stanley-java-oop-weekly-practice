package week09;

/** One class can satisfy several independent interface contracts. */
public class MultipleInterfacesDemo {
    interface Camera { void takePhoto(); }
    interface MusicPlayer { void playTrack(String title); }
    interface Navigator { void showRoute(String destination); }

    static class SmartDevice implements Camera, MusicPlayer, Navigator {
        private final String model;
        SmartDevice(String model) { this.model = model; }
        public void takePhoto() { System.out.println(model + " captured a photo."); }
        public void playTrack(String title) { System.out.println("Playing: " + title); }
        public void showRoute(String destination) { System.out.println("Route to " + destination + " displayed."); }
    }

    public static void main(String[] args) {
        SmartDevice device = new SmartDevice("Kifaa One");
        Camera camera = device;
        MusicPlayer player = device;
        camera.takePhoto();
        player.playTrack("Coastline");
        device.showRoute("Mombasa");
    }
}
