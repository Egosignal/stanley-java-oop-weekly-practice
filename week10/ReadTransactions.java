package week10;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Reads and displays each line from a text file with safe error reporting. */
public class ReadTransactions {
    public static void main(String[] args) {
        Path file = Paths.get("week10", "transactions.txt");
        if (!Files.exists(file)) {
            System.out.println("No transaction log exists yet: " + file);
            return;
        }
        try {
            for (String line : Files.readAllLines(file)) System.out.println(line);
        } catch (IOException error) {
            System.out.println("Unable to read log: " + error.getMessage());
        }
    }
}
