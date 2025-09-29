import java.util.Comparator;

public class MarsvinNameC implements Comparator<Marsvin> {

    @Override
    public int compare(Marsvin o1, Marsvin o2) {
        return o1.getName().compareToIgnoreCase(o2.getName());
        }
    }