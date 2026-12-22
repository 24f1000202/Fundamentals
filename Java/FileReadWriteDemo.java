import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class FileReadWriteDemo {

    private static final Path FILE_PATH = Paths.get("plants.txt");

    public static void main(String[] args) {
        try {
            // write creates the file or replaces existing contents
            Files.write(FILE_PATH, Arrays.asList("Tulsi", "Cactus"));

            // readalllines gives the file contents so the loop can print each line
            for (String plantName : Files.readAllLines(FILE_PATH)) {
                System.out.println(plantName);
            }
        } catch (IOException exception) {
            System.out.println("File error: " + exception.getMessage());
        }
    }
}

/* output
java FileReadWriteDemo
Tulsi
Cactus
*/