package test.java.com.apps.quantitymeasurement;

import main.java.com.apps.quantitymeasurement.Length;
import main.java.com.apps.quantitymeasurement.constants.LengthUnit;
import org.junit.Test;

import static main.java.com.apps.quantitymeasurement.QuantityMeasurementApp.*;
import static org.junit.Assert.*;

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
        Length val1 = new Length(10.00, LengthUnit.INCH);
        Length val2 = new Length(10.00, LengthUnit.INCH);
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
        Length val1 = new Length(10.00, LengthUnit.INCH);
        Length val2 = new Length(20.00, LengthUnit.INCH);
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
        Length val1 = new Length(12.00, LengthUnit.INCH);
        Length val2 = new Length(1.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void tesEquality_YardToInch_Comparison() {
        Length val1 = new Length(36.00, LengthUnit.INCH);
        Length val2 = new Length(1.00, LengthUnit.YARD);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void tesEquality_CMToInch_Comparison() {
        Length val1 = new Length(0.393701, LengthUnit.INCH);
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
        Length val1 = new Length(10.00, LengthUnit.INCH);
        Length val2 = val1;
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // invalid unit check
    @Test
    public void tesEquality_InvalidUnit_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Length val1 = new Length(10.00, LengthUnit.valueOf("METER"));
        });
    }

    @Test
    public void tesEquality_NaNORInfinite_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Length val = new Length(Double.NaN, LengthUnit.FEET);
            Length expectedVal = demonstrateLengthConversion(val, null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Length val = new Length(Double.POSITIVE_INFINITY, LengthUnit.INCH);
            Length expectedVal = demonstrateLengthConversion(val, null);
        });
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
        Length val1 = new Length(10.00, LengthUnit.INCH);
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
    public void tesEquality_NullUnit_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Length val = new Length(12.00, LengthUnit.INCH);
            Length expectedVal = demonstrateLengthConversion(val, null);
        });
    }

    // conversion check
    @Test
    public void testConversion_FeetToInches() {
        Length val = demonstrateLengthConversion(1.00, LengthUnit.FEET, LengthUnit.INCH);
        Length expectedVal = new Length(12.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_InchesToFeet(){
        Length val = demonstrateLengthConversion(12.00, LengthUnit.INCH, LengthUnit.FEET);
        Length expectedVal = new Length(1.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_YardToInches(){
        Length val = demonstrateLengthConversion(1.00, LengthUnit.YARD, LengthUnit.INCH);
        Length expectedVal = new Length(36.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_InchesToYard(){
        Length val = demonstrateLengthConversion(36.00, LengthUnit.INCH, LengthUnit.YARD);
        Length expectedVal = new Length(1.00, LengthUnit.YARD);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_CMToInches(){
        Length val = demonstrateLengthConversion(2.54, LengthUnit.CM, LengthUnit.INCH);
        Length expectedVal = new Length(1.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_InchesToCM(){
        Length val = demonstrateLengthConversion(1.00, LengthUnit.INCH, LengthUnit.CM);
        Length expectedVal = new Length(2.54, LengthUnit.CM);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_FeetToYard(){
        Length val = demonstrateLengthConversion(3.00, LengthUnit.FEET, LengthUnit.YARD);
        Length expectedVal = new Length(1.00, LengthUnit.YARD);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_YardToFeet(){
        Length val = demonstrateLengthConversion(1.00, LengthUnit.YARD, LengthUnit.FEET);
        Length expectedVal = new Length(3.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_FeetToCM(){
        Length val = demonstrateLengthConversion(1.00, LengthUnit.FEET, LengthUnit.CM);
        Length expectedVal = new Length(30.48, LengthUnit.CM);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_CMToFeet(){
        Length val = demonstrateLengthConversion(30.48, LengthUnit.CM, LengthUnit.FEET);
        Length expectedVal = new Length(1.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_CMToYard(){
        Length val = demonstrateLengthConversion(91.44, LengthUnit.CM, LengthUnit.YARD);
        Length expectedVal = new Length(1.00, LengthUnit.YARD);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_YardToCM(){
        Length val = demonstrateLengthConversion(1.00, LengthUnit.YARD, LengthUnit.CM);
        Length expectedVal = new Length(91.44, LengthUnit.CM);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_RoundTrip_PreservesValue(){
        Length val = demonstrateLengthConversion(10.00, LengthUnit.FEET, LengthUnit.INCH);
        Length expectedVal = new Length(120.00, LengthUnit.INCH);
        Length roundTripped = demonstrateLengthConversion(expectedVal, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(val, roundTripped));
    }

    @Test
    public void testConversion_ZeroValue(){
        Length val = demonstrateLengthConversion(0.00, LengthUnit.FEET, LengthUnit.INCH);
        Length expectedVal = new Length(0.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void testConversion_NegativeValue(){
        Length val = demonstrateLengthConversion(-10.00, LengthUnit.FEET, LengthUnit.INCH);
        Length expectedVal = new Length(-120.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    // test addition
    @Test
    public void testAddition_FeetAndInch(){
        Length val1 = new Length(1.00, LengthUnit.FEET);
        Length val2 = new Length(2.00, LengthUnit.INCH);
        Length actual = demonstrateLengthAddition(val1, val2);
        Length expected = new Length(14.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(actual, expected));
    }

    @Test
    public void testAddition_FeetAndInch_WithTargetUnitSpecified(){
        Length val1 = new Length(1.00, LengthUnit.FEET);
        Length val2 = new Length(24.00, LengthUnit.INCH);
        Length actual = demonstrateLengthAdditionWithTargetUnit(val1, val2, LengthUnit.FEET);
        Length expected = new Length(3.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(actual, expected));
    }
}
