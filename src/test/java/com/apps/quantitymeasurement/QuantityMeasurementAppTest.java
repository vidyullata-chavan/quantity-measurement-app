package test.java.com.apps.quantitymeasurement;

import main.java.com.apps.quantitymeasurement.Length;
import main.java.com.apps.quantitymeasurement.constants.LengthUnit;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class QuantityMeasurementAppTest {

    // same value
    @Test
    public void testEquality_FeetToFeet_SameValue() {
        Length val1 = new Length(10.00, LengthUnit.FEET);
        Length val2 = new Length(10.00, LengthUnit.FEET);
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
    public void testEquality_Yard_SameValue() {
        Length val1 = new Length(10.00, LengthUnit.YARD);
        Length val2 = new Length(10.00, LengthUnit.YARD);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_CM_SameValue() {
        Length val1 = new Length(10.00, LengthUnit.CM);
        Length val2 = new Length(10.00, LengthUnit.CM);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // different value
    @Test
    public void testEquality_FeetToFeet_DifferentValue() {
        Length val1 = new Length(10.00, LengthUnit.FEET);
        Length val2 = new Length(20.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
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
    public void testEquality_Yard_DifferentValue() {
        Length val1 = new Length(10.00, LengthUnit.YARD);
        Length val2 = new Length(20.00, LengthUnit.YARD);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_CM_DifferentValue() {
        Length val1 = new Length(10.00, LengthUnit.CM);
        Length val2 = new Length(20.00, LengthUnit.CM);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    // different unit comparison
    @Test
    public void tesEquality_FeetToInch_Comparison() {
        Length val1 = new Length(12.00, LengthUnit.INCHES);
        Length val2 = new Length(1.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void tesEquality_YardToInch_Comparison() {
        Length val1 = new Length(36.00, LengthUnit.INCHES);
        Length val2 = new Length(1.00, LengthUnit.YARD);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void tesEquality_CMToInch_Comparison() {
        Length val1 = new Length(0.393701, LengthUnit.INCHES);
        Length val2 = new Length(1.00, LengthUnit.CM);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // same reference check
    @Test
    public void testEquality_Feet_SameReference() {
        Length val1 = new Length(10.00, LengthUnit.FEET);
        Length val2 = val1;
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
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

    // invalid unit check
    @Test
    public void tesEquality_InvalidUnit() {
        Length val1 = new Length(12.00, LengthUnit.INCHES);
        String val2 = "some string";
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    // null check
    @Test
    public void testEquality_Feet_NullComparison() {
        Length val1 = new Length(10.00, LengthUnit.FEET);
        Boolean actual = val1.equals(null);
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
    public void testEquality_Yard_NullComparison() {
        Length val1 = new Length(10.00, LengthUnit.YARD);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void testEquality_CM_NullComparison() {
        Length val1 = new Length(10.00, LengthUnit.CM);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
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
