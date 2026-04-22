public class QuantityMeasurementApp {

    // Compare two values in feet
    public boolean areFeetEqual(double value1, double value2) {
        return Double.compare(value1, value2) == 0;
    }

    public static void main(String[] args) {
        QuantityMeasurementApp app = new QuantityMeasurementApp();

        double feet1 = 3.0;
        double feet2 = 3.0;

        boolean result = app.areFeetEqual(feet1, feet2);
        System.out.println("Are the two values equal? " + result);
    }
}
