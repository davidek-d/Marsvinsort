import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class MarsvinTest {
    public static void main(String[] args) {

        String fileName = "marsvinStats.txt";
        FileHandler fh = new FileHandler();

        fh.createFile(fileName);
        fh.writeToFile(fileName);
        fh.readData(fileName);

        ArrayList<Marsvin> marsvinArrayList = FileHandler.readData(String fileName) {
            System.out.println("\nAlle marsvin i filen");
            int count = 1;
            for (Marsvin m : Marsvin) {
                System.out.println(count + ". " + r);
                count++;
            }

        }
    }
}