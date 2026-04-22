import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    @Test
    void testFeetEqualityTrue() {
        assertTrue(QuantityMeasurementApp.checkFeetEquality(5.0, 5.0));
    }

    @Test
    void testFeetEqualityFalse() {
        assertFalse(QuantityMeasurementApp.checkFeetEquality(5.0, 6.0));
    }

    @Test
    void testInchesEqualityTrue() {
        assertTrue(QuantityMeasurementApp.checkInchesEquality(10.0, 10.0));
    }

    @Test
    void testInchesEqualityFalse() {
        assertFalse(QuantityMeasurementApp.checkInchesEquality(10.0, 12.0));
    }

    @Test
    void testFeetNaNThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Feet(Double.NaN));
    }

    @Test
    void testInchesNaNThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Inches(Double.NaN));
    }
}
