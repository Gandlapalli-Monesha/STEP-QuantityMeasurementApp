import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityLengthTest {

    @Test
    void testFeetEqualsInches() {
        QuantityLength feet = new QuantityLength(1.0, Unit.FEET);
        QuantityLength inches = new QuantityLength(12.0, Unit.INCHES);
        assertTrue(feet.isEqual(inches));
    }

    @Test
    void testFeetNotEqualInches() {
        QuantityLength feet = new QuantityLength(1.0, Unit.FEET);
        QuantityLength inches = new QuantityLength(10.0, Unit.INCHES);
        assertFalse(feet.isEqual(inches));
    }

    @Test
    void testMultipleFeetEqualsInches() {
        QuantityLength feet = new QuantityLength(2.0, Unit.FEET);
        QuantityLength inches = new QuantityLength(24.0, Unit.INCHES);
        assertTrue(feet.isEqual(inches));
    }

    @Test
    void testNaNThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityLength(Double.NaN, Unit.FEET));
    }

    @Test
    void testNullUnitThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityLength(10.0, null));
    }
}
