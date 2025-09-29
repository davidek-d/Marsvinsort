import java.util.Comparator;

public class MarsvinRaceC implements Comparator<Marsvin> {

    @Override
    public int compare(Marsvin o1, Marsvin o2) {
        return o1.getRace().compareToIgnoreCase(o2.getRace());
    }
}
