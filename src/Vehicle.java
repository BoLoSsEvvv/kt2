import java.util.Objects;

public abstract class Vehicle implements Comparable<Vehicle> {
    protected String plateNumber;
    protected double dailyRate;

    public Vehicle(String plateNumber, double dailyRate) {
        this.plateNumber = plateNumber;
        this.dailyRate = dailyRate;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public abstract double calculateRentalCost(int days);

    @Override
    public String toString() {
        return plateNumber + " — " + dailyRate + " ₽/сутки";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Vehicle)) {
            return false;
        }
        Vehicle other = (Vehicle) object;
        return Objects.equals(plateNumber, other.plateNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(plateNumber);
    }

    @Override
    public int compareTo(Vehicle other) {
        return Double.compare(dailyRate, other.dailyRate);
    }
}
