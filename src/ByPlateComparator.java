import java.util.Comparator;

public class ByPlateComparator implements Comparator<Vehicle> {
    @Override
    public int compare(Vehicle first, Vehicle second) {
        return first.getPlateNumber().compareTo(second.getPlateNumber());
    }
}
