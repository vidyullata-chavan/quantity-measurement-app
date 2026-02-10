package test.java.com.apps.quantitymeasurement;

import main.java.com.apps.quantitymeasurement.Length;
import main.java.com.apps.quantitymeasurement.Weight;
import main.java.com.apps.quantitymeasurement.constants.LengthUnit;
import main.java.com.apps.quantitymeasurement.constants.WeightUnit;
import org.junit.Test;

import static main.java.com.apps.quantitymeasurement.QuantityMeasurementApp.*;
import static org.junit.Assert.*;

public class QuantityMeasurementAppTest {

    /* Test cases for Length Measurement */
    // same value
    @Test
    public void LengthTestEquality_FeetToFeet_SameValue() {
        Length val1 = new Length(10.00, LengthUnit.FEET);
        Length val2 = new Length(10.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Inch_SameValue() {
        Length val1 = new Length(10.00, LengthUnit.INCH);
        Length val2 = new Length(10.00, LengthUnit.INCH);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Yard_SameValue() {
        Length val1 = new Length(10.00, LengthUnit.YARD);
        Length val2 = new Length(10.00, LengthUnit.YARD);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_CM_SameValue() {
        Length val1 = new Length(10.00, LengthUnit.CM);
        Length val2 = new Length(10.00, LengthUnit.CM);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // different value
    @Test
    public void LengthTestEquality_FeetToFeet_DifferentValue() {
        Length val1 = new Length(10.00, LengthUnit.FEET);
        Length val2 = new Length(20.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Inch_DifferentValue() {
        Length val1 = new Length(10.00, LengthUnit.INCH);
        Length val2 = new Length(20.00, LengthUnit.INCH);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Yard_DifferentValue() {
        Length val1 = new Length(10.00, LengthUnit.YARD);
        Length val2 = new Length(20.00, LengthUnit.YARD);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_CM_DifferentValue() {
        Length val1 = new Length(10.00, LengthUnit.CM);
        Length val2 = new Length(20.00, LengthUnit.CM);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    // different unit comparison
    @Test
    public void LengthTesEquality_FeetToInch_Comparison() {
        Length val1 = new Length(12.00, LengthUnit.INCH);
        Length val2 = new Length(1.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTesEquality_YardToInch_Comparison() {
        Length val1 = new Length(36.00, LengthUnit.INCH);
        Length val2 = new Length(1.00, LengthUnit.YARD);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTesEquality_CMToInch_Comparison() {
        Length val1 = new Length(0.393701, LengthUnit.INCH);
        Length val2 = new Length(1.00, LengthUnit.CM);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // same reference check
    @Test
    public void LengthTestEquality_Feet_SameReference() {
        Length val1 = new Length(10.00, LengthUnit.FEET);
        Length val2 = val1;
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Inch_SameReference() {
        Length val1 = new Length(10.00, LengthUnit.INCH);
        Length val2 = val1;
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // invalid unit check
    @Test
    public void LengthTesEquality_InvalidUnit_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Length val1 = new Length(10.00, LengthUnit.valueOf("METER"));
        });
    }

    @Test
    public void LengthTesEquality_NaNORInfinite_Throws() {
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
    public void LengthTestEquality_Feet_NullComparison() {
        Length val1 = new Length(10.00, LengthUnit.FEET);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Inch_NullComparison() {
        Length val1 = new Length(10.00, LengthUnit.INCH);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Yard_NullComparison() {
        Length val1 = new Length(10.00, LengthUnit.YARD);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_CM_NullComparison() {
        Length val1 = new Length(10.00, LengthUnit.CM);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTesEquality_NullUnit_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Length val = new Length(12.00, LengthUnit.INCH);
            Length expectedVal = demonstrateLengthConversion(val, null);
        });
    }

    // conversion check
    @Test
    public void LengthTestConversion_FeetToInches() {
        Length val = demonstrateLengthConversion(1.00, LengthUnit.FEET, LengthUnit.INCH);
        Length expectedVal = new Length(12.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_InchesToFeet(){
        Length val = demonstrateLengthConversion(12.00, LengthUnit.INCH, LengthUnit.FEET);
        Length expectedVal = new Length(1.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_YardToInches(){
        Length val = demonstrateLengthConversion(1.00, LengthUnit.YARD, LengthUnit.INCH);
        Length expectedVal = new Length(36.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_InchesToYard(){
        Length val = demonstrateLengthConversion(36.00, LengthUnit.INCH, LengthUnit.YARD);
        Length expectedVal = new Length(1.00, LengthUnit.YARD);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_CMToInches(){
        Length val = demonstrateLengthConversion(2.54, LengthUnit.CM, LengthUnit.INCH);
        Length expectedVal = new Length(1.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_InchesToCM(){
        Length val = demonstrateLengthConversion(1.00, LengthUnit.INCH, LengthUnit.CM);
        Length expectedVal = new Length(2.54, LengthUnit.CM);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_FeetToYard(){
        Length val = demonstrateLengthConversion(3.00, LengthUnit.FEET, LengthUnit.YARD);
        Length expectedVal = new Length(1.00, LengthUnit.YARD);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_YardToFeet(){
        Length val = demonstrateLengthConversion(1.00, LengthUnit.YARD, LengthUnit.FEET);
        Length expectedVal = new Length(3.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_FeetToCM(){
        Length val = demonstrateLengthConversion(1.00, LengthUnit.FEET, LengthUnit.CM);
        Length expectedVal = new Length(30.48, LengthUnit.CM);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_CMToFeet(){
        Length val = demonstrateLengthConversion(30.48, LengthUnit.CM, LengthUnit.FEET);
        Length expectedVal = new Length(1.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_CMToYard(){
        Length val = demonstrateLengthConversion(91.44, LengthUnit.CM, LengthUnit.YARD);
        Length expectedVal = new Length(1.00, LengthUnit.YARD);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_YardToCM(){
        Length val = demonstrateLengthConversion(1.00, LengthUnit.YARD, LengthUnit.CM);
        Length expectedVal = new Length(91.44, LengthUnit.CM);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_RoundTrip_PreservesValue(){
        Length val = demonstrateLengthConversion(10.00, LengthUnit.FEET, LengthUnit.INCH);
        Length expectedVal = new Length(120.00, LengthUnit.INCH);
        Length roundTripped = demonstrateLengthConversion(expectedVal, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(val, roundTripped));
    }

    @Test
    public void LengthTestConversion_ZeroValue(){
        Length val = demonstrateLengthConversion(0.00, LengthUnit.FEET, LengthUnit.INCH);
        Length expectedVal = new Length(0.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_NegativeValue(){
        Length val = demonstrateLengthConversion(-10.00, LengthUnit.FEET, LengthUnit.INCH);
        Length expectedVal = new Length(-120.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    // test addition
    @Test
    public void LengthTestAddition_FeetAndInch(){
        Length val1 = new Length(1.00, LengthUnit.FEET);
        Length val2 = new Length(2.00, LengthUnit.INCH);
        Length actual = demonstrateLengthAddition(val1, val2);
        Length expected = new Length(14.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(actual, expected));
    }

    @Test
    public void LengthTestAddition_FeetAndInch_WithTargetUnitSpecified(){
        Length val1 = new Length(1.00, LengthUnit.FEET);
        Length val2 = new Length(24.00, LengthUnit.INCH);
        Length actual = demonstrateLengthAdditionWithTargetUnit(val1, val2, LengthUnit.FEET);
        Length expected = new Length(3.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(actual, expected));
    }


    /* Test cases for Weight Measurement */
    // same value
    @Test
    public void WeightTestEquality_KILOGRAM_SameValue() {
        Weight val1 = new Weight(10.00, WeightUnit.KILOGRAM);
        Weight val2 = new Weight(10.00, WeightUnit.KILOGRAM);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void WeightTestEquality_GRAM_SameValue() {
        Weight val1 = new Weight(10.00, WeightUnit.GRAM);
        Weight val2 = new Weight(10.00, WeightUnit.GRAM);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // different value
    @Test
    public void WeightTestEquality_GRAM_DifferentValue() {
        Weight val1 = new Weight(10.00, WeightUnit.GRAM);
        Weight val2 = new Weight(20.00, WeightUnit.GRAM);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void WeightTestEquality_MILLIGRAM_DifferentValue() {
        Weight val1 = new Weight(10.00, WeightUnit.MILLIGRAM);
        Weight val2 = new Weight(20.00, WeightUnit.MILLIGRAM);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    // different unit comparison
    @Test
    public void WeightTesEquality_KGToGram_Comparison() {
        Weight val1 = new Weight(1000.00, WeightUnit.GRAM);
        Weight val2 = new Weight(1.00, WeightUnit.KILOGRAM);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // same reference check
    @Test
    public void WeightTestEquality_OUNCE_SameReference() {
        Weight val1 = new Weight(10.00, WeightUnit.OUNCE);
        Weight val2 = val1;
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // invalid unit check
    @Test
    public void WeightTesEquality_InvalidUnit_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Weight val1 = new Weight(10.00, WeightUnit.valueOf("METER"));
        });
    }

    @Test
    public void WeightTesEquality_NaNORInfinite_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Weight val = new Weight(Double.NaN, WeightUnit.KILOGRAM);
            Weight expectedVal = demonstrateWeightConversion(val, null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Weight val = new Weight(Double.POSITIVE_INFINITY, WeightUnit.GRAM);
            Weight expectedVal = demonstrateWeightConversion(val, null);
        });
    }

    // null check
    @Test
    public void WeightTestEquality_Feet_NullComparison() {
        Weight val1 = new Weight(10.00, WeightUnit.MILLIGRAM);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void WeightTestEquality_Inch_NullComparison() {
        Weight val1 = new Weight(10.00, WeightUnit.OUNCE);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void WeightTestEquality_Yard_NullComparison() {
        Weight val1 = new Weight(10.00, WeightUnit.POUND);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    // conversion check
    @Test
    public void WeightTestConversion_KGToGram() {
        Weight val = demonstrateWeightConversion(1.00, WeightUnit.KILOGRAM, WeightUnit.GRAM);
        Weight expectedVal = new Weight(1000.00, WeightUnit.GRAM);
        assertTrue(demonstrateWeightEquality(val, expectedVal));
    }

    // test addition
    @Test
    public void WeightTestAddition_KGAndGram(){
        Weight val1 = new Weight(1.00, WeightUnit.KILOGRAM);
        Weight val2 = new Weight(2000.00, WeightUnit.GRAM);
        Weight actual = demonstrateWeightAddition(val1, val2);
        Weight expected = new Weight(3000.00, WeightUnit.GRAM);
        assertTrue(demonstrateWeightEquality(actual, expected));
    }

    @Test
    public void WeightTestAddition_FeetAndInch_WithTargetUnitSpecified(){
        Weight val1 = new Weight(1.00, WeightUnit.KILOGRAM);
        Weight val2 = new Weight(2000.00, WeightUnit.GRAM);
        Weight actual = demonstrateWeightAdditionWithTargetUnit(val1, val2, WeightUnit.KILOGRAM);
        Weight expected = new Weight(3.00, WeightUnit.KILOGRAM);
        assertTrue(demonstrateWeightEquality(actual, expected));
    }
}
