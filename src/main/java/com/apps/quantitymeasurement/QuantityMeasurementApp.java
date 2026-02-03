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

    // Main method to demonstrate extended unit support
    public static void main(String[] args) {
        Length lengthInFeet = new Length(1.0, LengthUnit.FEET);
        Length lengthInInches = new Length(12.0, LengthUnit.INCH);

        System.out.println("Are 1 foot and 12 inches equal? " +
                demonstrateLengthEquality(lengthInFeet, lengthInInches));

        Length lengthInYards = new Length(1.0, LengthUnit.YARD);
        Length lengthInFeet2 = new Length(3.0, LengthUnit.FEET);

        System.out.println("Are 1 yard and 3 feet equal? " +
                demonstrateLengthEquality(lengthInYards, lengthInFeet2));

        Length lengthInCm = new Length(2.54, LengthUnit.CM);
        Length lengthInInches2 = new Length(1.0, LengthUnit.INCH);

        System.out.println("Are 2.54 cm and 1 inch equal? " +
                demonstrateLengthEquality(lengthInCm, lengthInInches2));

        // Demonstrate conversion
        Length convertedLength = demonstrateLengthConversion(-1.0, LengthUnit.FEET, LengthUnit.INCH);
        System.out.println("1 foot in inches: " + convertedLength);

        convertedLength = demonstrateLengthConversion(lengthInYards, LengthUnit.INCH);
        System.out.println("1 yard in inches: " + convertedLength);

        convertedLength = demonstrateLengthConversion(1.0, LengthUnit.YARD, LengthUnit.FEET);
        System.out.println("1 yard in feet: " + convertedLength);

        convertedLength = demonstrateLengthConversion(1.0, LengthUnit.YARD, LengthUnit.CM);
        System.out.println("1 yard in cm: " + convertedLength);

        convertedLength = demonstrateLengthConversion(1.0, LengthUnit.INCH, LengthUnit.CM);
        System.out.println("1 inch in cm: " + convertedLength);
    }
}