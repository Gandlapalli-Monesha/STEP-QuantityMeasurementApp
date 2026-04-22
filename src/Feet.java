public class Feet {
    private final double value;

    public Feet(double value) {
        if (Double.isNaN(value)) {
            throw new IllegalArgumentException("Value must be numeric");
        }
        this.value = value;
    }

    public boolean isEqual(Feet other) {
        return Double.compare(this.value, other.value) == 0;
    }
}
