package test.java.com.apps.quantitymeasurement;

import main.java.com.apps.quantitymeasurement.QuantityMeasurementApp.Feet;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class QuantityMeasurementAppTest {

    @Test
    public void testEquality_SameValue() {
        Feet val1 = new Feet(10.00);
        Feet val2 = new Feet(10.00);

        Boolean actual = val1.equals(val2);
        Boolean expected = true;

         assertEquals(expected, actual);
    }

    @Test
    public void testEquality_DifferentValue() {
        Feet val1 = new Feet(10.00);
        Feet val2 = new Feet(20.00);

        Boolean actual = val1.equals(val2);
        Boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_NullComparison() {
        Feet val1 = new Feet(10.00);

        Boolean actual = val1.equals(null);
        Boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_DifferentClass() {
        Feet val1 = new Feet(10.00);
        String val2 = "DiffClass";

        Boolean actual = val1.equals(val2);
        Boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_SameReference() {
        Feet val1 = new Feet(10.00);
        Feet val2 = val1;

        Boolean actual = val1.equals(val2);
        Boolean expected = true;

        assertEquals(expected, actual);
    }
}
