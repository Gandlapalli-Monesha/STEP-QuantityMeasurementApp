public class QuantityMeasurementApp {

    public static boolean checkFeetEquality(double value1, double value2) {
        Feet f1 = new Feet(value1);
        Feet f2 = new Feet(value2);
        return f1.isEqual(f2);
    }

    public static boolean checkInchesEquality(double value1, double value2) {
        Inches i1 = new Inches(value1);
        Inches i2 = new Inches(value2);
        return i1.isEqual(i2);
    }

    public static void main(String[] args) {
        System.out.println("Feet equality: " + checkFeetEquality(3.0, 3.0));
        System.out.println("Inches equality: " + checkInchesEquality(12.0, 12.0));
    }
}
