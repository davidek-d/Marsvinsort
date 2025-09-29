import java.util.Comparator;

public class MarsvinWeightC implements Comparator<Marsvin> {

    @Override
    public int compare(Marsvin o1, Marsvin o2) {
        return Integer.compare(o1.getFoodWeight(), o1.getFoodWeight());
    }
}
