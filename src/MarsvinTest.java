import java.util.List;

public class MarsvinTest {
    public static void main(String[] args) {

        String fileName = "marsvinstats.txt";
        FileHandler fh = new FileHandler();

        fh.createFile(fileName);
        fh.writeToFile(fileName);
        List<Marsvin> marsvinArrayList = fh.readData(fileName);

        System.out.println("\nAlle marsvin i filen");
        int count = 1;
        for (Marsvin marsvin : marsvinArrayList) {
            System.out.println(count + ". " + marsvin);
            count++;
        }
    }
}
