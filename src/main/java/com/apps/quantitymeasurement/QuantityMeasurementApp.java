package main.java.com.apps.quantitymeasurement;

import main.java.com.apps.quantitymeasurement.constants.LengthUnit;
import main.java.com.apps.quantitymeasurement.constants.WeightUnit;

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

    /**
     * Demonstrate addition of second QuantityLength to first QuantityLength
     * with target unit
     * @param length1 the first QuantityLength instance
     * @param length2 the second QuantityLength instance
     * @param targetUnit the target unit for the result
     * @return a new Length instance representing the sum of two length in target unit
     */
    public static Length demonstrateLengthAdditionWithTargetUnit(Length length1, Length length2, LengthUnit targetUnit) {
        return length1.add(length2, targetUnit);
    }

    // New methods for weight functionality

    /**
     * Demonstrate weight equality between to Weight instances
     * @param weight1 the first QuantityWeight instance
     * @param weight2 the second QuantityWeight instance
     * @return true if the two weights are equal, false otherwise
     */
    public static boolean demonstrateWeightEquality(Weight weight1, Weight weight2) {
        return weight1.equals(weight2);
    }


    /**
     * Demonstrate weight equality between to QuantityWeight instances
     * @param weight1 the first QuantityWeight instance
     * @param weight2 the second QuantityWeight instance
     * @return true if the two weights are equal, false otherwise
     */
    public static boolean demonstrateWeightComparison(Weight weight1, Weight weight2) {
        return weight1.compare(weight2);
    }


    /**
     * Demonstrate weight conversion from one unit to another
     * @param value the weight value to convert
     * @param fromUnit the unit of the value
     * @param toUnit the target unit to convert to
     * @return a new QuantityWeight instance representing the converted weight
     */
    public static Weight demonstrateWeightConversion(Double value, WeightUnit fromUnit, WeightUnit toUnit) {
        Weight weight = new Weight(value, fromUnit);
        return weight.convertTo(toUnit);
    }


    /**
     * Demonstrate weight conversion from one QuantityWeight instance to another unit
     * @param weight the QuantityWeight instance to convert
     * @param toUnit the target unit to convert to
     * @return a new QuantityWeight instance representing the converted weight
     */
    public static Weight demonstrateWeightConversion(Weight weight, WeightUnit toUnit) {
        return weight.convertTo(toUnit);
    }

    /**
     * Demonstrate addition of second QuantityWeight to first QuantityWeight
     * @param weight1 the first QuantityWeight instance
     * @param weight2 the second QuantityWeight instance
     * @return a new QuantityWeight instance representing the sum of the two
     */
    public static Weight demonstrateWeightAddition(Weight weight1, Weight weight2) {
        return weight1.add(weight2);
    }

    /**
     * Demonstrate addition of second QuantityWeight to first QuantityWeight
     * with target unit
     * @param weight1 the first QuantityWeight instance
     * @param weight2 the second QuantityWeight instance
     * @param targetUnit the target unit for the result
     * @return a new Weight instance representing the sum of two weight in target unit
     */
    public static Weight demonstrateWeightAdditionWithTargetUnit(Weight weight1, Weight weight2, WeightUnit targetUnit) {
        return weight1.add(weight2, targetUnit);
    }

    /**
     * Main method to demonstrate extended unit support
     * Tests each of the implemented functionalities
     * @param args command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Length Measurement");
        Length lengthInFeet = new Length(1.0, LengthUnit.FEET);
        Length lengthInInches = new Length(12.0, LengthUnit.INCH);
        System.out.println("Demonstrating Length equality: " + demonstrateLengthEquality(lengthInFeet, lengthInInches));
        System.out.println("Demonstrating Length comparison: " + demonstrateLengthComparison(lengthInFeet, lengthInInches));
        System.out.println("Demonstrating Length conversion: " + demonstrateLengthConversion(1.0, LengthUnit.FEET, LengthUnit.INCH));
        System.out.println("Demonstrating Length addition: " + demonstrateLengthAddition(lengthInFeet, lengthInInches));
        System.out.println("Demonstrating Length addition with target unit: " + demonstrateLengthAdditionWithTargetUnit(lengthInFeet, lengthInInches, LengthUnit.FEET));

        System.out.println("Weight Measurement");
        Weight weightInFeet = new Weight(1.0, WeightUnit.KILOGRAM);
        Weight weightInInches = new Weight(1000.0, WeightUnit.GRAM);
        System.out.println("Demonstrating Weight equality: " + demonstrateWeightEquality(weightInFeet, weightInInches));
        System.out.println("Demonstrating Weight comparison: " + demonstrateWeightComparison(weightInFeet, weightInInches));
        System.out.println("Demonstrating Weight conversion: " + demonstrateWeightConversion(1.0, WeightUnit.KILOGRAM, WeightUnit.GRAM));
        System.out.println("Demonstrating Weight addition: " + demonstrateWeightAddition(weightInFeet, weightInInches));
        System.out.println("Demonstrating Weight addition with target unit: " + demonstrateWeightAdditionWithTargetUnit(weightInFeet, weightInInches, WeightUnit.GRAM));
    }
}