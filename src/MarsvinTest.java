import java.util.Collections;
import java.util.List;

public class MarsvinTest {
    public static void main(String[] args) {

        String fileName = "marsvinstats.txt";
        FileHandler fh = new FileHandler();

        fh.createFile(fileName);
        fh.writeToFile(fileName);

        //laver liste ud fra marsvin class som hedder marsvinarraylist som bruger file handler readdata metode
        // med vores fil navn.
        List<Marsvin> marsvinArrayList = fh.readData(fileName);

        //printout for alle marsvin i arraylist
        System.out.println("\nAlle marsvin i filen");
        int count = 1;
        for (Marsvin marsvin : marsvinArrayList) {
            System.out.println(count + ". " + marsvin);
            count++;
        }

        //navne sortering efter class sorterings metoden
        Collections.sort(marsvinArrayList, new MarsvinNameC());
            System.out.println("Sorted by name: ");
            System.out.println(marsvinArrayList + "\n");

        //race
        Collections.sort(marsvinArrayList, new MarsvinRaceC());
        System.out.println("Sorted by race: ");
        System.out.println(marsvinArrayList + "\n");

        //vægt
        Collections.sort(marsvinArrayList, new MarsvinWeightC());
        System.out.println("Sorted by weight: ");
        System.out.println(marsvinArrayList + "\n");
    }
}
