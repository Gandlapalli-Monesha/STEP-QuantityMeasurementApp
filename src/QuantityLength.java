public class QuantityLength {
    private final double value;
    private final Unit unit;

    public QuantityLength(double value, Unit unit) {
        if (Double.isNaN(value)) {
            throw new IllegalArgumentException("Value must be numeric");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Unit type must be provided");
        }
        this.value = value;
        this.unit = unit;
    }

    public boolean isEqual(QuantityLength other) {
        double thisInBase = this.unit.toBaseUnit(this.value);
        double otherInBase = other.unit.toBaseUnit(other.value);
        return Double.compare(thisInBase, otherInBase) == 0;
    }
    QuantityLength q1 = new QuantityLength(1.0, Unit.FEET);
    QuantityLength q2 = new QuantityLength(12.0, Unit.INCHES);

        System.out.println("Are they equal? " + q1.isEqual(q2));

    QuantityLength q3 = new QuantityLength(2.0, Unit.FEET);
    QuantityLength q4 = new QuantityLength(24.0, Unit.INCHES);

        System.out.println("Are they equal? " + q3.isEqual(q4));
}
