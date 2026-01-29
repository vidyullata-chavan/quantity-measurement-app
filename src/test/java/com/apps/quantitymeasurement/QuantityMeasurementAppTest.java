package test.java.com.apps.quantitymeasurement;

import main.java.com.apps.quantitymeasurement.QuantityMeasurementApp.Inches;
import main.java.com.apps.quantitymeasurement.QuantityMeasurementApp.Feet;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class QuantityMeasurementAppTest {

    @Test
    public void testFeetEquality_SameValue() {
        Feet val1 = new Feet(10.00);
        Feet val2 = new Feet(10.00);

        Boolean actual = val1.equals(val2);
        Boolean expected = true;

         assertEquals(expected, actual);
    }

    @Test
    public void testFeetEquality_DifferentValue() {
        Feet val1 = new Feet(10.00);
        Feet val2 = new Feet(20.00);

        Boolean actual = val1.equals(val2);
        Boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testFeetEquality_NullComparison() {
        Feet val1 = new Feet(10.00);

        Boolean actual = val1.equals(null);
        Boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testFeetEquality_DifferentClass() {
        Feet val1 = new Feet(10.00);
        String val2 = "DiffClass";

        Boolean actual = val1.equals(val2);
        Boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testFeetEquality_SameReference() {
        Feet val1 = new Feet(10.00);
        Feet val2 = val1;

        Boolean actual = val1.equals(val2);
        Boolean expected = true;

        assertEquals(expected, actual);
    }

    @Test
    public void testInchEquality_SameValue() {
        Inches val1 = new Inches(10.00);
        Inches val2 = new Inches(10.00);

        Boolean actual = val1.equals(val2);
        Boolean expected = true;

        assertEquals(expected, actual);
    }

    @Test
    public void testInchEquality_DifferentValue() {
        Inches val1 = new Inches(10.00);
        Inches val2 = new Inches(20.00);

        Boolean actual = val1.equals(val2);
        Boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testInchEquality_NullComparison() {
        Inches val1 = new Inches(10.00);

        Boolean actual = val1.equals(null);
        Boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testInchEquality_DifferentClass() {
        Inches val1 = new Inches(10.00);
        String val2 = "DiffClass";

        Boolean actual = val1.equals(val2);
        Boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testInchEquality_SameReference() {
        Inches val1 = new Inches(10.00);
        Inches val2 = val1;

        Boolean actual = val1.equals(val2);
        Boolean expected = true;

        assertEquals(expected, actual);
    }

    @Test
    public void testFeetToInchEquality_FeetToInch() {
        Inches val1 = new Inches(12.00);
        Feet val2 = new Feet(1.00);

        Boolean actual = val1.equals(val2);
        Boolean expected = true;

        assertEquals(expected, actual);
    }
}
