import java.io.*;
import java.nio.file.*;
public class FileUtility {
    // Method to write content to a file (overwrite mode)
    public static void writeFile(String filename, String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(content);
            System.out.println("✔ File written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
    // Method to read and print file content
    public static void readFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            System.out.println("\n📄 File Content:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
    // Method to append content to an existing file
    public static void appendToFile(String filename, String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write("\n" + content);
            System.out.println("✔ Content appended successfully.");
        } catch (IOException e) {
            System.out.println("Error appending to file: " + e.getMessage());
        }
    }
    // Method to modify specific text in the file
    public static void modifyFile(String filename, String oldText, String newText) {
        try {
            Path path = Paths.get(filename);
            String content = Files.readString(path);

            content = content.replace(oldText, newText);

            Files.writeString(path, content);
            System.out.println("✔ File modified successfully.");
        } catch (IOException e) {
            System.out.println("Error modifying file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String filename = "sample.txt";

        // 1. Write initial content
        writeFile(filename, "This is the initial content of the file.");

        // 2. Read the file
        readFile(filename);

        // 3. Append more content
        appendToFile(filename, "This line is appended to the file.");

        // 4. Read after appending
        readFile(filename);

        // 5. Modify specific text
        modifyFile(filename, "initial", "updated");

        // 6. Final read
        readFile(filename);
    }
}
