package test.java.com.apps.quantitymeasurement;

import main.java.com.apps.quantitymeasurement.Length;
import main.java.com.apps.quantitymeasurement.constants.LengthUnit;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class QuantityMeasurementAppTest {

    @Test
    public void testEquality_FeetToFeet_SameValue() {
        Length val1 = new Length(10.00, LengthUnit.FEET);
        Length val2 = new Length(10.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_FeetToFeet_DifferentValue() {
        Length val1 = new Length(10.00, LengthUnit.FEET);
        Length val2 = new Length(20.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_Feet_NullComparison() {
        Length val1 = new Length(10.00, LengthUnit.FEET);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_Feet_SameReference() {
        Length val1 = new Length(10.00, LengthUnit.FEET);
        Length val2 = val1;

        Boolean actual = val1.equals(val2);
        Boolean expected = true;

        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_Inch_SameValue() {
        Length val1 = new Length(10.00, LengthUnit.INCHES);
        Length val2 = new Length(10.00, LengthUnit.INCHES);

        Boolean actual = val1.equals(val2);
        Boolean expected = true;

        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_Inch_DifferentValue() {
        Length val1 = new Length(10.00, LengthUnit.INCHES);
        Length val2 = new Length(20.00, LengthUnit.INCHES);

        Boolean actual = val1.equals(val2);
        Boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_Inch_NullComparison() {
        Length val1 = new Length(10.00, LengthUnit.INCHES);

        Boolean actual = val1.equals(null);
        Boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_Inch_SameReference() {
        Length val1 = new Length(10.00, LengthUnit.INCHES);
        Length val2 = val1;

        Boolean actual = val1.equals(val2);
        Boolean expected = true;

        assertEquals(expected, actual);
    }

    @Test
    public void tesEquality_FeetToInch_Comparison() {
        Length val1 = new Length(12.00, LengthUnit.INCHES);
        Length val2 = new Length(1.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void tesEquality_InvalidUnit() {
        Length val1 = new Length(12.00, LengthUnit.INCHES);
        Length val2 = new Length(1.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void tesEquality_NullUnit() {
        Length val1 = new Length(12.00, LengthUnit.INCHES);
        Length val2 = new Length(1.00, null);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }
}
