package week05;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/** GUI traffic cycle driven by a Swing Timer, so each update runs on the EDT. */
public class TrafficLightWindow {
    private int elapsed, duration, green, amber = 4, red = 20;
    private Timer timer;
    private final JLabel status = new JLabel("Ready");
    private final SignalPanel signal = new SignalPanel();

    private void show() {
        JFrame frame = new JFrame("Traffic Signal");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JSpinner seconds = new JSpinner(new SpinnerNumberModel(60, 1, 3600, 1));
        JButton start = new JButton("Start");
        JPanel controls = new JPanel(); controls.add(new JLabel("Seconds:")); controls.add(seconds); controls.add(start);
        frame.add(controls, BorderLayout.NORTH); frame.add(signal, BorderLayout.CENTER); frame.add(status, BorderLayout.SOUTH);
        start.addActionListener(event -> {
            if (timer != null && timer.isRunning()) timer.stop();
            duration = (Integer) seconds.getValue();
            green = 30;
            elapsed = 0;
            timer = new Timer(1000, tick -> advance());
            status.setText("Running");
            timer.start();
        });
        frame.setSize(280, 410); frame.setLocationRelativeTo(null); frame.setVisible(true);
    }

    private void advance() {
        if (elapsed >= duration) { timer.stop(); signal.setLight("OFF"); status.setText("Complete"); return; }
        int phase = elapsed % (green + amber + red);
        String color = phase < green ? "GREEN" : phase < green + amber ? "AMBER" : "RED";
        signal.setLight(color);
        status.setText("Second " + (elapsed + 1) + " of " + duration + " — " + color);
        elapsed++;
    }

    private static class SignalPanel extends JPanel {
        private String active = "OFF";
        void setLight(String color) { active = color; repaint(); }
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            int x = (getWidth() - 96) / 2, y = Math.max(12, (getHeight() - 248) / 2);
            graphics.setColor(Color.DARK_GRAY); graphics.fillRoundRect(x, y, 96, 248, 20, 20);
            draw(graphics, x + 18, y + 14, "RED", Color.RED, new Color(80, 20, 20));
            draw(graphics, x + 18, y + 92, "AMBER", Color.ORANGE, new Color(80, 55, 15));
            draw(graphics, x + 18, y + 170, "GREEN", Color.GREEN, new Color(15, 75, 25));
        }
        private void draw(Graphics graphics, int x, int y, String color, Color on, Color off) {
            graphics.setColor(active.equals(color) ? on : off); graphics.fillOval(x, y, 60, 60);
        }
    }

    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new TrafficLightWindow().show()); }
}
