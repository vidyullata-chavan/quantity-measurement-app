package test.java.com.apps.quantitymeasurement;

//import main.java.com.apps.quantitymeasurement.Length;
//import main.java.com.apps.quantitymeasurement.Weight;
import main.java.com.apps.quantitymeasurement.LengthUnit;
import main.java.com.apps.quantitymeasurement.Quantity;
import main.java.com.apps.quantitymeasurement.VolumeUnit;
import main.java.com.apps.quantitymeasurement.WeightUnit;
import org.junit.Test;

import static main.java.com.apps.quantitymeasurement.QuantityMeasurementApp.*;
import static org.junit.Assert.*;

public class QuantityMeasurementAppTest {

    /* Test cases for Quantity<LengthUnit> Measurement */
    // same value
    @Test
    public void LengthTestEquality_FeetToFeet_SameValue() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.FEET);
        Quantity<LengthUnit> val2 = new Quantity<>(10.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Inch_SameValue() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.INCH);
        Quantity<LengthUnit> val2 = new Quantity<>(10.00, LengthUnit.INCH);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Yard_SameValue() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.YARD);
        Quantity<LengthUnit> val2 = new Quantity<>(10.00, LengthUnit.YARD);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_CM_SameValue() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.CM);
        Quantity<LengthUnit> val2 = new Quantity<>(10.00, LengthUnit.CM);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // different value
    @Test
    public void LengthTestEquality_FeetToFeet_DifferentValue() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.FEET);
        Quantity<LengthUnit> val2 = new Quantity<>(20.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Inch_DifferentValue() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.INCH);
        Quantity<LengthUnit> val2 = new Quantity<>(20.00, LengthUnit.INCH);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Yard_DifferentValue() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.YARD);
        Quantity<LengthUnit> val2 = new Quantity<>(20.00, LengthUnit.YARD);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_CM_DifferentValue() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.CM);
        Quantity<LengthUnit> val2 = new Quantity<>(20.00, LengthUnit.CM);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    // different unit comparison
    @Test
    public void LengthTesEquality_FeetToInch_Comparison() {
        Quantity<LengthUnit> val1 = new Quantity<>(12.00, LengthUnit.INCH);
        Quantity<LengthUnit> val2 = new Quantity<>(1.00, LengthUnit.FEET);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTesEquality_YardToInch_Comparison() {
        Quantity<LengthUnit> val1 = new Quantity<>(36.00, LengthUnit.INCH);
        Quantity<LengthUnit> val2 = new Quantity<>(1.00, LengthUnit.YARD);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTesEquality_CMToInch_Comparison() {
        Quantity<LengthUnit> val1 = new Quantity<>(0.393701, LengthUnit.INCH);
        Quantity<LengthUnit> val2 = new Quantity<>(1.00, LengthUnit.CM);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // same reference check
    @Test
    public void LengthTestEquality_Feet_SameReference() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.FEET);
        Quantity<LengthUnit> val2 = val1;
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Inch_SameReference() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.INCH);
        Quantity<LengthUnit> val2 = val1;
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // invalid unit check
    @Test
    public void LengthTesEquality_InvalidUnit_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.valueOf("METER"));
        });
    }

    @Test
    public void LengthTesEquality_NaNORInfinite_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Quantity<LengthUnit> val = new Quantity<>(Double.NaN, LengthUnit.FEET);
            Quantity<LengthUnit> expectedVal = demonstrateLengthConversion(val, null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Quantity<LengthUnit> val = new Quantity<>(Double.POSITIVE_INFINITY, LengthUnit.INCH);
            Quantity<LengthUnit> expectedVal = demonstrateLengthConversion(val, null);
        });
    }

    // null check
    @Test
    public void LengthTestEquality_Feet_NullComparison() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.FEET);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Inch_NullComparison() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.INCH);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_Yard_NullComparison() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.YARD);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTestEquality_CM_NullComparison() {
        Quantity<LengthUnit> val1 = new Quantity<>(10.00, LengthUnit.CM);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void LengthTesEquality_NullUnit_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Quantity<LengthUnit> val = new Quantity<>(12.00, LengthUnit.INCH);
            Quantity<LengthUnit> expectedVal = demonstrateLengthConversion(val, null);
        });
    }

    // conversion check
    @Test
    public void LengthTestConversion_FeetToInches() {
        Quantity<LengthUnit> val = demonstrateLengthConversion(1.00, LengthUnit.FEET, LengthUnit.INCH);
        Quantity<LengthUnit> expectedVal = new Quantity<>(12.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_InchesToFeet(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(12.00, LengthUnit.INCH, LengthUnit.FEET);
        Quantity<LengthUnit> expectedVal = new Quantity<>(1.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_YardToInches(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(1.00, LengthUnit.YARD, LengthUnit.INCH);
        Quantity<LengthUnit> expectedVal = new Quantity<>(36.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_InchesToYard(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(36.00, LengthUnit.INCH, LengthUnit.YARD);
        Quantity<LengthUnit> expectedVal = new Quantity<>(1.00, LengthUnit.YARD);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_CMToInches(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(2.54, LengthUnit.CM, LengthUnit.INCH);
        Quantity<LengthUnit> expectedVal = new Quantity<>(1.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_InchesToCM(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(1.00, LengthUnit.INCH, LengthUnit.CM);
        Quantity<LengthUnit> expectedVal = new Quantity<>(2.54, LengthUnit.CM);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_FeetToYard(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(3.00, LengthUnit.FEET, LengthUnit.YARD);
        Quantity<LengthUnit> expectedVal = new Quantity<>(1.00, LengthUnit.YARD);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_YardToFeet(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(1.00, LengthUnit.YARD, LengthUnit.FEET);
        Quantity<LengthUnit> expectedVal = new Quantity<>(3.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_FeetToCM(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(1.00, LengthUnit.FEET, LengthUnit.CM);
        Quantity<LengthUnit> expectedVal = new Quantity<>(30.48, LengthUnit.CM);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_CMToFeet(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(30.48, LengthUnit.CM, LengthUnit.FEET);
        Quantity<LengthUnit> expectedVal = new Quantity<>(1.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_CMToYard(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(91.44, LengthUnit.CM, LengthUnit.YARD);
        Quantity<LengthUnit> expectedVal = new Quantity<>(1.00, LengthUnit.YARD);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_YardToCM(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(1.00, LengthUnit.YARD, LengthUnit.CM);
        Quantity<LengthUnit> expectedVal = new Quantity<>(91.44, LengthUnit.CM);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_RoundTrip_PreservesValue(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(10.00, LengthUnit.FEET, LengthUnit.INCH);
        Quantity<LengthUnit> expectedVal = new Quantity<>(120.00, LengthUnit.INCH);
        Quantity<LengthUnit> roundTripped = demonstrateLengthConversion(expectedVal, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(val, roundTripped));
    }

    @Test
    public void LengthTestConversion_ZeroValue(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(0.00, LengthUnit.FEET, LengthUnit.INCH);
        Quantity<LengthUnit> expectedVal = new Quantity<>(0.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    @Test
    public void LengthTestConversion_NegativeValue(){
        Quantity<LengthUnit> val = demonstrateLengthConversion(-10.00, LengthUnit.FEET, LengthUnit.INCH);
        Quantity<LengthUnit> expectedVal = new Quantity<>(-120.00, LengthUnit.INCH);
        assertTrue(demonstrateLengthEquality(val, expectedVal));
    }

    // test addition
    @Test
    public void LengthTestAddition_FeetAndInch(){
        Quantity<LengthUnit> val1 = new Quantity<>(1.00, LengthUnit.FEET);
        Quantity<LengthUnit> val2 = new Quantity<>(12.00, LengthUnit.INCH);
        Quantity<LengthUnit> actual = demonstrateLengthAddition(val1, val2);
        Quantity<LengthUnit> expected = new Quantity<>(2.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(actual, expected));
    }

    @Test
    public void LengthTestAddition_FeetAndInch_WithTargetUnitSpecified(){
        Quantity<LengthUnit> val1 = new Quantity<>(1.00, LengthUnit.FEET);
        Quantity<LengthUnit> val2 = new Quantity<>(24.00, LengthUnit.INCH);
        Quantity<LengthUnit> actual = demonstrateLengthAdditionWithTargetUnit(val1, val2, LengthUnit.FEET);
        Quantity<LengthUnit> expected = new Quantity<>(3.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(actual, expected));
    }

    // test Subtraction
    @Test
    public void LengthTestSubtraction_FeetAndInch(){
        Quantity<LengthUnit> val1 = new Quantity<>(2.00, LengthUnit.FEET);
        Quantity<LengthUnit> val2 = new Quantity<>(12.00, LengthUnit.INCH);
        Quantity<LengthUnit> actual = demonstrateLengthSubtraction(val1, val2);
        Quantity<LengthUnit> expected = new Quantity<>(1.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(actual, expected));
    }

    @Test
    public void LengthTestSubtraction_FeetAndInch_WithTargetUnitSpecified(){
        Quantity<LengthUnit> val1 = new Quantity<>(2.00, LengthUnit.FEET);
        Quantity<LengthUnit> val2 = new Quantity<>(24.00, LengthUnit.INCH);
        Quantity<LengthUnit> actual = demonstrateLengthSubtractionWithTargetUnit(val1, val2, LengthUnit.FEET);
        Quantity<LengthUnit> expected = new Quantity<>(0.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(actual, expected));
    }

    // test Division
    @Test
    public void LengthTestDivision_FeetAndInch(){
        Quantity<LengthUnit> val1 = new Quantity<>(2.00, LengthUnit.FEET);
        Quantity<LengthUnit> val2 = new Quantity<>(2.00, LengthUnit.INCH);
        Quantity<LengthUnit> actual = demonstrateLengthDivision(val1, val2);
        Quantity<LengthUnit> expected = new Quantity<>(1.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(actual, expected));
    }

    @Test
    public void LengthTestDivision_FeetAndInch_WithTargetUnitSpecified(){
        Quantity<LengthUnit> val1 = new Quantity<>(2.00, LengthUnit.FEET);
        Quantity<LengthUnit> val2 = new Quantity<>(2.00, LengthUnit.INCH);
        Quantity<LengthUnit> actual = demonstrateLengthDivisionWithTargetUnit(val1, val2, LengthUnit.FEET);
        Quantity<LengthUnit> expected = new Quantity<>(1.00, LengthUnit.FEET);
        assertTrue(demonstrateLengthEquality(actual, expected));
    }


    /* Test cases for Quantity<WeightUnit> Measurement */
    // same value
    @Test
    public void WeightTestEquality_KILOGRAM_SameValue() {
        Quantity<WeightUnit> val1 = new Quantity<>(10.00, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> val2 = new Quantity<>(10.00, WeightUnit.KILOGRAM);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void WeightTestEquality_GRAM_SameValue() {
        Quantity<WeightUnit> val1 = new Quantity<>(10.00, WeightUnit.GRAM);
        Quantity<WeightUnit> val2 = new Quantity<>(10.00, WeightUnit.GRAM);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // different value
    @Test
    public void WeightTestEquality_GRAM_DifferentValue() {
        Quantity<WeightUnit> val1 = new Quantity<>(10.00, WeightUnit.GRAM);
        Quantity<WeightUnit> val2 = new Quantity<>(20.00, WeightUnit.GRAM);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void WeightTestEquality_MILLIGRAM_DifferentValue() {
        Quantity<WeightUnit> val1 = new Quantity<>(10.00, WeightUnit.MILLIGRAM);
        Quantity<WeightUnit> val2 = new Quantity<>(20.00, WeightUnit.MILLIGRAM);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    // different unit comparison
    @Test
    public void WeightTesEquality_KGToGram_Comparison() {
        Quantity<WeightUnit> val1 = new Quantity<>(1000.00, WeightUnit.GRAM);
        Quantity<WeightUnit> val2 = new Quantity<>(1.00, WeightUnit.KILOGRAM);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // same reference check
    @Test
    public void WeightTestEquality_OUNCE_SameReference() {
        Quantity<WeightUnit> val1 = new Quantity<>(10.00, WeightUnit.OUNCE);
        Quantity<WeightUnit> val2 = val1;
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // invalid unit check
    @Test
    public void WeightTesEquality_InvalidUnit_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Quantity<WeightUnit> val1 = new Quantity<>(10.00, WeightUnit.valueOf("METER"));
        });
    }

    @Test
    public void WeightTesEquality_NaNORInfinite_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Quantity<WeightUnit> val = new Quantity<>(Double.NaN, WeightUnit.KILOGRAM);
            Quantity<WeightUnit> expectedVal = demonstrateWeightConversion(val, null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Quantity<WeightUnit> val = new Quantity<>(Double.POSITIVE_INFINITY, WeightUnit.GRAM);
            Quantity<WeightUnit> expectedVal = demonstrateWeightConversion(val, null);
        });
    }

    // null check
    @Test
    public void WeightTestEquality_Feet_NullComparison() {
        Quantity<WeightUnit> val1 = new Quantity<>(10.00, WeightUnit.MILLIGRAM);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void WeightTestEquality_Inch_NullComparison() {
        Quantity<WeightUnit> val1 = new Quantity<>(10.00, WeightUnit.OUNCE);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void WeightTestEquality_Yard_NullComparison() {
        Quantity<WeightUnit> val1 = new Quantity<>(10.00, WeightUnit.POUND);
        Boolean actual = val1.equals(null);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    // conversion check
    @Test
    public void WeightTestConversion_KGToGram() {
        Quantity<WeightUnit> val = demonstrateWeightConversion(1.00, WeightUnit.KILOGRAM, WeightUnit.GRAM);
        Quantity<WeightUnit> expectedVal = new Quantity<>(1000.00, WeightUnit.GRAM);
        assertTrue(demonstrateWeightEquality(val, expectedVal));
    }

    // test addition
    @Test
    public void WeightTestAddition_KGAndGram(){
        Quantity<WeightUnit> val1 = new Quantity<>(1.00, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> val2 = new Quantity<>(2000.00, WeightUnit.GRAM);
        Quantity<WeightUnit> actual = demonstrateWeightAddition(val1, val2);
        Quantity<WeightUnit> expected = new Quantity<>(3000.00, WeightUnit.GRAM);
        assertTrue(demonstrateWeightEquality(actual, expected));
    }

    @Test
    public void WeightTestAddition_FeetAndInch_WithTargetUnitSpecified(){
        Quantity<WeightUnit> val1 = new Quantity<>(1.00, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> val2 = new Quantity<>(2000.00, WeightUnit.GRAM);
        Quantity<WeightUnit> actual = demonstrateWeightAdditionWithTargetUnit(val1, val2, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> expected = new Quantity<>(3.00, WeightUnit.KILOGRAM);
        assertTrue(demonstrateWeightEquality(actual, expected));
    }

    // test Subtraction
    @Test
    public void WeightTestSubtraction_KGAndGram(){
        Quantity<WeightUnit> val1 = new Quantity<>(3.00, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> val2 = new Quantity<>(2000.00, WeightUnit.GRAM);
        Quantity<WeightUnit> actual = demonstrateWeightSubtraction(val1, val2);
        Quantity<WeightUnit> expected = new Quantity<>(1000.00, WeightUnit.GRAM);
        assertTrue(demonstrateWeightEquality(actual, expected));
    }

    @Test
    public void WeightTestSubtraction_FeetAndInch_WithTargetUnitSpecified(){
        Quantity<WeightUnit> val1 = new Quantity<>(3.00, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> val2 = new Quantity<>(2000.00, WeightUnit.GRAM);
        Quantity<WeightUnit> actual = demonstrateWeightSubtractionWithTargetUnit(val1, val2, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> expected = new Quantity<>(1.00, WeightUnit.KILOGRAM);
        assertTrue(demonstrateWeightEquality(actual, expected));
    }


    // test Division
    @Test
    public void WeightTestDivision_KGAndGram(){
        Quantity<WeightUnit> val1 = new Quantity<>(2.00, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> val2 = new Quantity<>(2.00, WeightUnit.GRAM);
        Quantity<WeightUnit> actual = demonstrateWeightDivision(val1, val2);
        Quantity<WeightUnit> expected = new Quantity<>(1000.00, WeightUnit.GRAM);
        assertTrue(demonstrateWeightEquality(actual, expected));
    }

    @Test
    public void WeightTestDivision_FeetAndInch_WithTargetUnitSpecified(){
        Quantity<WeightUnit> val1 = new Quantity<>(2.00, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> val2 = new Quantity<>(2.00, WeightUnit.GRAM);
        Quantity<WeightUnit> actual = demonstrateWeightDivisionWithTargetUnit(val1, val2, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> expected = new Quantity<>(1.00, WeightUnit.KILOGRAM);
        assertTrue(demonstrateWeightEquality(actual, expected));
    }


    /* Test cases for Quantity<VolumeUnit> Measurement */
    // same value
    @Test
    public void VolumeTestEquality_LITRE_SameValue() {
        Quantity<VolumeUnit> val1 = new Quantity<>(10.00, VolumeUnit.LITRE);
        Quantity<VolumeUnit> val2 = new Quantity<>(10.00, VolumeUnit.LITRE);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void VolumeTestEquality_MILLILITRE_SameValue() {
        Quantity<VolumeUnit> val1 = new Quantity<>(10.00, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> val2 = new Quantity<>(10.00, VolumeUnit.MILLILITRE);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // different value
    @Test
    public void VolumeTestEquality_LITRE_DifferentValue() {
        Quantity<VolumeUnit> val1 = new Quantity<>(10.00, VolumeUnit.LITRE);
        Quantity<VolumeUnit> val2 = new Quantity<>(20.00, VolumeUnit.LITRE);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    @Test
    public void VolumeTestEquality_GALLON_DifferentValue() {
        Quantity<VolumeUnit> val1 = new Quantity<>(10.00, VolumeUnit.GALLON);
        Quantity<VolumeUnit> val2 = new Quantity<>(20.00, VolumeUnit.GALLON);
        Boolean actual = val1.equals(val2);
        Boolean expected = false;
        assertEquals(expected, actual);
    }

    // different unit comparison
    @Test
    public void VolumeTesEquality_Comparison() {
        Quantity<VolumeUnit> val1 = new Quantity<>(1000.00, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> val2 = new Quantity<>(1.00, VolumeUnit.LITRE);
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // same reference check
    @Test
    public void VolumeTestEquality_GALLON_SameReference() {
        Quantity<VolumeUnit> val1 = new Quantity<>(10.00, VolumeUnit.GALLON);
        Quantity<VolumeUnit> val2 = val1;
        Boolean actual = val1.equals(val2);
        Boolean expected = true;
        assertEquals(expected, actual);
    }

    // invalid unit check
    @Test
    public void VolumeTestEquality_InvalidUnit_Throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Quantity<VolumeUnit> val1 = new Quantity<>(10.00, VolumeUnit.valueOf("METER"));
        });
    }

    // conversion check
    @Test
    public void VolumeTestConversion() {
        Quantity<VolumeUnit> val = demonstrateVolumeConversion(1.00, VolumeUnit.LITRE, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> expectedVal = new Quantity<>(1000.00, VolumeUnit.MILLILITRE);
        assertTrue(demonstrateVolumeEquality(val, expectedVal));
    }

    // test addition
    @Test
    public void VolumeTestAddition(){
        Quantity<VolumeUnit> val1 = new Quantity<>(1.00, VolumeUnit.LITRE);
        Quantity<VolumeUnit> val2 = new Quantity<>(2000.00, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> actual = demonstrateVolumeAddition(val1, val2);
        Quantity<VolumeUnit> expected = new Quantity<>(3000.00, VolumeUnit.MILLILITRE);
        assertTrue(demonstrateVolumeEquality(actual, expected));
    }

    @Test
    public void VolumeTestAddition_WithTargetUnitSpecified(){
        Quantity<VolumeUnit> val1 = new Quantity<>(1.00, VolumeUnit.LITRE);
        Quantity<VolumeUnit> val2 = new Quantity<>(2000.00, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> actual = demonstrateVolumeAdditionWithTargetUnit(val1, val2, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> expected = new Quantity<>(3.00, VolumeUnit.LITRE);
        assertTrue(demonstrateVolumeEquality(actual, expected));
    }

    // test Subtraction
    @Test
    public void VolumeTestSubtraction(){
        Quantity<VolumeUnit> val1 = new Quantity<>(1.00, VolumeUnit.LITRE);
        Quantity<VolumeUnit> val2 = new Quantity<>(2000.00, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> actual = demonstrateVolumeSubtraction(val1, val2);
        Quantity<VolumeUnit> expected = new Quantity<>(-1000.00, VolumeUnit.MILLILITRE);
        assertTrue(demonstrateVolumeEquality(actual, expected));
    }

    @Test
    public void VolumeTestSubtraction_WithTargetUnitSpecified(){
        Quantity<VolumeUnit> val1 = new Quantity<>(1.00, VolumeUnit.LITRE);
        Quantity<VolumeUnit> val2 = new Quantity<>(2000.00, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> actual = demonstrateVolumeSubtractionWithTargetUnit(val1, val2, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> expected = new Quantity<>(-1.00, VolumeUnit.LITRE);
        assertTrue(demonstrateVolumeEquality(actual, expected));
    }

    // test Division
    @Test
    public void VolumeTestDivision(){
        Quantity<VolumeUnit> val1 = new Quantity<>(2.00, VolumeUnit.LITRE);
        Quantity<VolumeUnit> val2 = new Quantity<>(2000.00, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> actual = demonstrateVolumeDivision(val1, val2);
        Quantity<VolumeUnit> expected = new Quantity<>(1000.00, VolumeUnit.MILLILITRE);
        assertTrue(demonstrateVolumeEquality(actual, expected));
    }

    @Test
    public void VolumeTestDivision_WithTargetUnitSpecified(){
        Quantity<VolumeUnit> val1 = new Quantity<>(3.00, VolumeUnit.LITRE);
        Quantity<VolumeUnit> val2 = new Quantity<>(2000.00, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> actual = demonstrateVolumeDivisionWithTargetUnit(val1, val2, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> expected = new Quantity<>(1.50, VolumeUnit.LITRE);
        assertTrue(demonstrateVolumeEquality(actual, expected));
    }
}
