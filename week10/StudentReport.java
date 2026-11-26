package week10;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.Map;

/** Reads a simple CSV, calculates pass status, and saves a summary report. */
public class StudentReport {
    public static void main(String[] args) {
        Path input = Paths.get("week10", "students.csv");
        Path output = Paths.get("week10", "report.txt");
        Map<String, String> outcomes = new LinkedHashMap<>();
        int count = 0, total = 0;

        try (BufferedReader reader = Files.newBufferedReader(input)) {
            String row;
            reader.readLine(); // header
            while ((row = reader.readLine()) != null) {
                String[] cells = row.split(",", -1);
                if (cells.length != 3) continue;
                int mark = Integer.parseInt(cells[2].trim());
                if (mark < 0 || mark > 100) continue;
                outcomes.put(cells[1].trim(), mark >= 50 ? "PASS" : "RETRY");
                count++;
                total += mark;
            }
        } catch (IOException | NumberFormatException error) {
            System.out.println("Could not process input: " + error.getMessage());
            return;
        }

        try (BufferedWriter writer = Files.newBufferedWriter(output)) {
            writer.write("Students processed: " + count);
            writer.newLine();
            writer.write("Average mark: " + (count == 0 ? "n/a" : String.format("%.1f", total / (double) count)));
            writer.newLine();
            for (Map.Entry<String, String> entry : outcomes.entrySet()) {
                writer.write(entry.getKey() + ": " + entry.getValue());
                writer.newLine();
            }
            System.out.println("Report saved to " + output);
        } catch (IOException error) {
            System.out.println("Could not write report: " + error.getMessage());
        }
    }
}
