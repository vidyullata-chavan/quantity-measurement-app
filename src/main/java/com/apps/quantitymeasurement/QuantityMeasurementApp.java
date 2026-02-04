package main.java.com.apps.quantitymeasurement;

import main.java.com.apps.quantitymeasurement.constants.LengthUnit;

public class QuantityMeasurementApp {

    /**
     * Demonstrate length equality between to QuantityLength instances
     * @param length1 the first QuantityLength instance
     * @param length2 the second QuantityLength instance
     * @return true if the two lengths are equal, false otherwise
     */
    public static boolean demonstrateLengthEquality(Length length1, Length length2) {
        return length1.equals(length2);
    }


    /**
     * Demonstrate length equality between to QuantityLength instances
     * @param length1 the first QuantityLength instance
     * @param length2 the second QuantityLength instance
     * @return true if the two lengths are equal, false otherwise
     */
    public static boolean demonstrateLengthComparison(Length length1, Length length2) {
        return length1.compare(length2);
    }

    
    /**
     * Demonstrate length conversion from one unit to another
     * @param value the length value to convert
     * @param fromUnit the unit of the value
     * @param toUnit the target unit to convert to
     * @return a new QuantityLength instance representing the converted length
     */
    public static Length demonstrateLengthConversion(Double value, LengthUnit fromUnit, LengthUnit toUnit) {
        Length length = new Length(value, fromUnit);
        return length.convertTo(toUnit);
    }


    /**
     * Demonstrate length conversion from one QuantityLength instance to another unit
     * @param length the QuantityLength instance to convert
     * @param toUnit the target unit to convert to
     * @return a new QuantityLength instance representing the converted length
     */
    public static Length demonstrateLengthConversion(Length length, LengthUnit toUnit) {
        return length.convertTo(toUnit);    
    }

    /**
     * Demonstrate addition of second QuantityLength to first QuantityLength
     * @param length1 the first QuantityLength instance
     * @param length2 the second QuantityLength instance
     * @return a new QuantityLength instance representing the sum of the two
     */
    public static Length demonstrateLengthAddition(Length length1, Length length2) {
        return length1.add(length2);
    }
    public static Length demonstrateLengthAdditionWithTargetUnit(Length length1, Length length2, LengthUnit targetUnit) {
        return length1.add(length2, targetUnit);
    }

    /**
     * Main method to demonstrate extended unit support
     * Tests each of the implemented functionalities
     * @param args command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Quantity Measurement Application with Extended Unit Support");
        Length lengthInFeet = new Length(1.0, LengthUnit.YARD);
        Length lengthInInches = new Length(12.0, LengthUnit.INCH);
        System.out.println("Demonstrating equality: " + demonstrateLengthEquality(lengthInFeet, lengthInInches));
        System.out.println("Demonstrating comparison: " + demonstrateLengthComparison(lengthInFeet, lengthInInches));
        System.out.println("Demonstrating conversion: " + demonstrateLengthConversion(1.0, LengthUnit.FEET, LengthUnit.INCH));
        System.out.println("Demonstrating addition: " + demonstrateLengthAddition(lengthInFeet, lengthInInches));
        System.out.println("Demonstrating addition: " + demonstrateLengthAdditionWithTargetUnit(lengthInFeet, lengthInInches, LengthUnit.FEET));
    }
}