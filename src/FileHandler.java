import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileHandler {

    public void createFile(String fileName) {
        try {
            File marsvinStats = new File(fileName);
            if (marsvinStats.createNewFile()) {
                System.out.println("File created: " + marsvinStats.getAbsolutePath());
            } else {
                System.out.println("Else statement used in createFile()");
            }

        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public void writeToFile(String fileName) {
        try {
            FileWriter dataLoad = new FileWriter(fileName);
            dataLoad.write("John;Glathaaret;250\nElisabeth;Rosen;125\nAdam;Rosen;175");
            dataLoad.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public ArrayList<Marsvin> readData(String fileName) {
        ArrayList<Marsvin> marsvinArray = new ArrayList<>();

        try {
            File file = new File(fileName);

            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String dataLine = sc.nextLine();
                marsvinArray.add(new Marsvin(dataLine));
            }
            sc.close();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return marsvinArray;
    }
}
