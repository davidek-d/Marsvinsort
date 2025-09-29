import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileHandler {

    public void createFile(String fileName) {
        try {
            File marsvinStats = new File(fileName);
            if (marsvinStats.createNewFile()) {
                System.out.println("File created: " + marsvinStats.getAbsolutePath());
            }
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public void writeToFile(String fileName) {
        try (FileWriter dataLoad = new FileWriter(fileName)) {
            dataLoad.write("John;Glathaaret;250\nElisabeth;Rosen;125\nAdam;Rosen;175\n");
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public List<Marsvin> readData(String fileName) {
        List<Marsvin> marsvinArray = new ArrayList<>();

        try (Scanner sc = new Scanner(new File(fileName))) {
            while (sc.hasNextLine()) {
                String dataLine = sc.nextLine();
                String[] parts = dataLine.split(";");
                if (parts.length != 3) {
                    continue;
                }
                String name = parts[0].trim();
                String race = parts[1].trim();
                int foodWeight;
                try {
                    foodWeight = Integer.parseInt(parts[2].trim());
                } catch (NumberFormatException e) {
                    continue;
                }
                marsvinArray.add(new Marsvin(name, race, foodWeight));
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return marsvinArray;
    }
}
