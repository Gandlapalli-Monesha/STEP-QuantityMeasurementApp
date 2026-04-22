public enum Unit {
    FEET(12.0),   // 1 foot = 12 inches
    INCHES(1.0);  // base unit is inches

    private final double conversionFactor;

    Unit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    public double toBaseUnit(double value) {
        return value * conversionFactor;
    }
}
