package main.java.com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    /**
     * Demonstrate length equality between to QuantityLength instances
     * @param length1 the first QuantityLength instance
     * @param length2 the second QuantityLength instance
     * @return true if the two lengths are equal, false otherwise
     */
    public static boolean demonstrateLengthEquality(Quantity<LengthUnit> length1, Quantity<LengthUnit> length2) {
        return length1.equals(length2);
    }


    /**
     * Demonstrate length equality between to QuantityLength instances
     * @param length1 the first QuantityLength instance
     * @param length2 the second QuantityLength instance
     * @return true if the two lengths are equal, false otherwise
     */
    public static boolean demonstrateLengthComparison(Quantity<LengthUnit> length1, Quantity<LengthUnit> length2) {
        return length1.compare(length2);
    }

    
    /**
     * Demonstrate length conversion from one unit to another
     * @param value the length value to convert
     * @param fromUnit the unit of the value
     * @param toUnit the target unit to convert to
     * @return a new QuantityLength instance representing the converted length
     */
    public static Quantity<LengthUnit> demonstrateLengthConversion(Double value, LengthUnit fromUnit, LengthUnit toUnit) {
        Quantity<LengthUnit> length = new Quantity<>(value, fromUnit);
        return length.convertTo(toUnit);
    }


    /**
     * Demonstrate length conversion from one QuantityLength instance to another unit
     * @param length the QuantityLength instance to convert
     * @param toUnit the target unit to convert to
     * @return a new QuantityLength instance representing the converted length
     */
    public static Quantity<LengthUnit> demonstrateLengthConversion(Quantity<LengthUnit> length, LengthUnit toUnit) {
        return length.convertTo(toUnit);    
    }

    /**
     * Demonstrate addition of second QuantityLength to first QuantityLength
     * @param length1 the first QuantityLength instance
     * @param length2 the second QuantityLength instance
     * @return a new QuantityLength instance representing the sum of the two
     */
    public static Quantity<LengthUnit> demonstrateLengthAddition(Quantity<LengthUnit> length1, Quantity<LengthUnit> length2) {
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
    public static Quantity<LengthUnit> demonstrateLengthAdditionWithTargetUnit(Quantity<LengthUnit> length1, Quantity<LengthUnit> length2, LengthUnit targetUnit) {
        return length1.add(length2, targetUnit);
    }

    /**
     * Demonstrate Subtraction of second QuantityLength to first QuantityLength
     * @param length1 the first QuantityLength instance
     * @param length2 the second QuantityLength instance
     * @return a new QuantityLength instance representing the Subtraction of the two
     */
    public static Quantity<LengthUnit> demonstrateLengthSubtraction(Quantity<LengthUnit> length1, Quantity<LengthUnit> length2) {
        return length1.subtract(length2);
    }

    /**
     * Demonstrate Subtraction of second QuantityLength to first QuantityLength
     * with target unit
     * @param length1 the first QuantityLength instance
     * @param length2 the second QuantityLength instance
     * @param targetUnit the target unit for the result
     * @return a new Length instance representing the Subtraction of two length in target unit
     */
    public static Quantity<LengthUnit> demonstrateLengthSubtractionWithTargetUnit(Quantity<LengthUnit> length1, Quantity<LengthUnit> length2, LengthUnit targetUnit) {
        return length1.subtract(length2, targetUnit);
    }

    /**
     * Demonstrate Division of second QuantityLength to first QuantityLength
     * @param length1 the first QuantityLength instance
     * @param length2 the second QuantityLength instance
     * @return a new QuantityLength instance representing the Division of the two
     */
    public static Quantity<LengthUnit> demonstrateLengthDivision(Quantity<LengthUnit> length1, Quantity<LengthUnit> length2) {
        return length1.divide(length2);
    }

    /**
     * Demonstrate Division of second QuantityLength to first QuantityLength
     * with target unit
     * @param length1 the first QuantityLength instance
     * @param length2 the second QuantityLength instance
     * @param targetUnit the target unit for the result
     * @return a new Length instance representing the Division of two length in target unit
     */
    public static Quantity<LengthUnit> demonstrateLengthDivisionWithTargetUnit(Quantity<LengthUnit> length1, Quantity<LengthUnit> length2, LengthUnit targetUnit) {
        return length1.divide(length2, targetUnit);
    }

    // Methods for weight functionality

    /**
     * Demonstrate weight equality between to Weight instances
     * @param weight1 the first QuantityWeight instance
     * @param weight2 the second QuantityWeight instance
     * @return true if the two weights are equal, false otherwise
     */
    public static boolean demonstrateWeightEquality(Quantity<WeightUnit> weight1, Quantity<WeightUnit> weight2) {
        return weight1.equals(weight2);
    }


    /**
     * Demonstrate weight equality between to QuantityWeight instances
     * @param weight1 the first QuantityWeight instance
     * @param weight2 the second QuantityWeight instance
     * @return true if the two weights are equal, false otherwise
     */
    public static boolean demonstrateWeightComparison(Quantity<WeightUnit> weight1, Quantity<WeightUnit> weight2) {
        return weight1.compare(weight2);
    }


    /**
     * Demonstrate weight conversion from one unit to another
     * @param value the weight value to convert
     * @param fromUnit the unit of the value
     * @param toUnit the target unit to convert to
     * @return a new QuantityWeight instance representing the converted weight
     */
    public static Quantity<WeightUnit> demonstrateWeightConversion(Double value, WeightUnit fromUnit, WeightUnit toUnit) {
        Quantity<WeightUnit> weight = new Quantity<>(value, fromUnit);
        return weight.convertTo(toUnit);
    }


    /**
     * Demonstrate weight conversion from one QuantityWeight instance to another unit
     * @param weight the QuantityWeight instance to convert
     * @param toUnit the target unit to convert to
     * @return a new QuantityWeight instance representing the converted weight
     */
    public static Quantity<WeightUnit> demonstrateWeightConversion(Quantity<WeightUnit> weight, WeightUnit toUnit) {
        return weight.convertTo(toUnit);
    }

    /**
     * Demonstrate addition of second QuantityWeight to first QuantityWeight
     * @param weight1 the first QuantityWeight instance
     * @param weight2 the second QuantityWeight instance
     * @return a new QuantityWeight instance representing the sum of the two
     */
    public static Quantity<WeightUnit> demonstrateWeightAddition(Quantity<WeightUnit> weight1, Quantity<WeightUnit> weight2) {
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
    public static Quantity<WeightUnit> demonstrateWeightAdditionWithTargetUnit(Quantity<WeightUnit> weight1, Quantity<WeightUnit> weight2, WeightUnit targetUnit) {
        return weight1.add(weight2, targetUnit);
    }

    /**
     * Demonstrate Subtraction of second QuantityWeight to first QuantityWeight
     * @param weight1 the first QuantityWeight instance
     * @param weight2 the second QuantityWeight instance
     * @return a new QuantityWeight instance representing the Subtraction of the two
     */
    public static Quantity<WeightUnit> demonstrateWeightSubtraction(Quantity<WeightUnit> weight1, Quantity<WeightUnit> weight2) {
        return weight1.subtract(weight2);
    }

    /**
     * Demonstrate Subtraction of second QuantityWeight to first QuantityWeight
     * with target unit
     * @param weight1 the first QuantityWeight instance
     * @param weight2 the second QuantityWeight instance
     * @param targetUnit the target unit for the result
     * @return a new Weight instance representing the Subtraction of two weight in target unit
     */
    public static Quantity<WeightUnit> demonstrateWeightSubtractionWithTargetUnit(Quantity<WeightUnit> weight1, Quantity<WeightUnit> weight2, WeightUnit targetUnit) {
        return weight1.subtract(weight2, targetUnit);
    }

    /**
     * Demonstrate Division of second QuantityWeight to first QuantityWeight
     * @param weight1 the first QuantityWeight instance
     * @param weight2 the second QuantityWeight instance
     * @return a new QuantityWeight instance representing the Division of the two
     */
    public static Quantity<WeightUnit> demonstrateWeightDivision(Quantity<WeightUnit> weight1, Quantity<WeightUnit> weight2) {
        return weight1.divide(weight2);
    }

    /**
     * Demonstrate Division of second QuantityWeight to first QuantityWeight
     * with target unit
     * @param weight1 the first QuantityWeight instance
     * @param weight2 the second QuantityWeight instance
     * @param targetUnit the target unit for the result
     * @return a new Weight instance representing the Division of two weight in target unit
     */
    public static Quantity<WeightUnit> demonstrateWeightDivisionWithTargetUnit(Quantity<WeightUnit> weight1, Quantity<WeightUnit> weight2, WeightUnit targetUnit) {
        return weight1.divide(weight2, targetUnit);
    }



    // Methods for volume functionality
    /**
     * Demonstrate weight equality between to Weight instances
     * @param volume1 the first QuantityWeight instance
     * @param volume2 the second QuantityWeight instance
     * @return true if the two weights are equal, false otherwise
     */
    public static boolean demonstrateVolumeEquality(Quantity<VolumeUnit> volume1, Quantity<VolumeUnit> volume2) {
        return volume1.equals(volume2);
    }


    /**
     * Demonstrate weight equality between to QuantityWeight instances
     * @param volume1 the first QuantityWeight instance
     * @param volume2 the second QuantityWeight instance
     * @return true if the two weights are equal, false otherwise
     */
    public static boolean demonstrateVolumeComparison(Quantity<VolumeUnit> volume1, Quantity<VolumeUnit> volume2) {
        return volume1.compare(volume2);
    }


    /**
     * Demonstrate weight conversion from one unit to another
     * @param value the weight value to convert
     * @param fromUnit the unit of the value
     * @param toUnit the target unit to convert to
     * @return a new QuantityWeight instance representing the converted weight
     */
    public static Quantity<VolumeUnit> demonstrateVolumeConversion(Double value, VolumeUnit fromUnit, VolumeUnit toUnit) {
        Quantity<VolumeUnit> volume1 = new Quantity<>(value, fromUnit);
        return volume1.convertTo(toUnit);
    }


    /**
     * Demonstrate weight conversion from one QuantityWeight instance to another unit
     * @param volume the QuantityWeight instance to convert
     * @param toUnit the target unit to convert to
     * @return a new QuantityWeight instance representing the converted weight
     */
    public static Quantity<VolumeUnit> demonstrateVolumeConversion(Quantity<VolumeUnit> volume, VolumeUnit toUnit) {
        return volume.convertTo(toUnit);
    }

    /**
     * Demonstrate addition of second QuantityWeight to first QuantityWeight
     * @param volume1 the first QuantityWeight instance
     * @param volume2 the second QuantityWeight instance
     * @return a new QuantityWeight instance representing the sum of the two
     */
    public static Quantity<VolumeUnit> demonstrateVolumeAddition(Quantity<VolumeUnit> volume1, Quantity<VolumeUnit> volume2) {
        return volume1.add(volume2);
    }

    /**
     * Demonstrate addition of second QuantityWeight to first QuantityWeight
     * with target unit
     * @param volume1 the first QuantityWeight instance
     * @param volume2 the second QuantityWeight instance
     * @param targetUnit the target unit for the result
     * @return a new Weight instance representing the sum of two weight in target unit
     */
    public static Quantity<VolumeUnit> demonstrateVolumeAdditionWithTargetUnit(Quantity<VolumeUnit> volume1, Quantity<VolumeUnit> volume2, VolumeUnit targetUnit) {
        return volume1.add(volume2, targetUnit);
    }

    /**
     * Demonstrate addition of second QuantityWeight to first QuantityWeight
     * @param volume1 the first QuantityWeight instance
     * @param volume2 the second QuantityWeight instance
     * @return a new QuantityWeight instance representing the sum of the two
     */
    public static Quantity<VolumeUnit> demonstrateVolumeDivision(Quantity<VolumeUnit> volume1, Quantity<VolumeUnit> volume2) {
        return volume1.divide(volume2);
    }

    /**
     * Demonstrate Division of second QuantityWeight to first QuantityWeight
     * with target unit
     * @param volume1 the first QuantityWeight instance
     * @param volume2 the second QuantityWeight instance
     * @param targetUnit the target unit for the result
     * @return a new Weight instance representing the Division of two weight in target unit
     */
    public static Quantity<VolumeUnit> demonstrateVolumeDivisionWithTargetUnit(Quantity<VolumeUnit> volume1, Quantity<VolumeUnit> volume2, VolumeUnit targetUnit) {
        return volume1.divide(volume2, targetUnit);
    }

    /**
     * Demonstrate subtraction of second QuantityWeight to first QuantityWeight
     * @param volume1 the first QuantityWeight instance
     * @param volume2 the second QuantityWeight instance
     * @return a new QuantityWeight instance representing the subtraction of the two
     */
    public static Quantity<VolumeUnit> demonstrateVolumeSubtraction(Quantity<VolumeUnit> volume1, Quantity<VolumeUnit> volume2) {
        return volume1.subtract(volume2);
    }

    /**
     * Demonstrate Subtraction of second QuantityWeight to first QuantityWeight
     * with target unit
     * @param volume1 the first QuantityWeight instance
     * @param volume2 the second QuantityWeight instance
     * @param targetUnit the target unit for the result
     * @return a new Weight instance representing the Subtraction of two weight in target unit
     */
    public static Quantity<VolumeUnit> demonstrateVolumeSubtractionWithTargetUnit(Quantity<VolumeUnit> volume1, Quantity<VolumeUnit> volume2, VolumeUnit targetUnit) {
        return volume1.subtract(volume2, targetUnit);
    }

    /**
     * Main method to demonstrate extended unit support
     * Tests each of the implemented functionalities
     * @param args command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Length Measurement");
        Quantity<LengthUnit> lengthInFeet = new Quantity<>(2.0, LengthUnit.FEET);
        Quantity<LengthUnit> lengthInInches = new Quantity<>(12.0, LengthUnit.INCH);
        System.out.println("Demonstrating Length equality: " + demonstrateLengthEquality(lengthInFeet, lengthInInches));
        System.out.println("Demonstrating Length comparison: " + demonstrateLengthComparison(lengthInFeet, lengthInInches));
        System.out.println("Demonstrating Length conversion: " + demonstrateLengthConversion(1.0, LengthUnit.FEET, LengthUnit.INCH));
        System.out.println("Demonstrating Length addition: " + demonstrateLengthAddition(lengthInFeet, lengthInInches));
        System.out.println("Demonstrating Length addition with target unit: " + demonstrateLengthAdditionWithTargetUnit(lengthInFeet, lengthInInches, LengthUnit.FEET));
        System.out.println("Demonstrating Length subtraction: " + demonstrateLengthSubtraction(lengthInFeet, lengthInInches));
        System.out.println("Demonstrating Length subtraction with target unit: " + demonstrateLengthSubtractionWithTargetUnit(lengthInFeet, lengthInInches, LengthUnit.FEET));
        System.out.println("Demonstrating Length division: " + demonstrateLengthDivision(lengthInFeet, lengthInInches));
        System.out.println("Demonstrating Length division with target unit: " + demonstrateLengthDivisionWithTargetUnit(lengthInFeet, lengthInInches, LengthUnit.FEET));

        System.out.println("Weight Measurement");
        Quantity<WeightUnit> weightInFeet = new Quantity<>(2.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> weightInInches = new Quantity<>(1000.0, WeightUnit.GRAM);
        System.out.println("Demonstrating Weight equality: " + demonstrateWeightEquality(weightInFeet, weightInInches));
        System.out.println("Demonstrating Weight comparison: " + demonstrateWeightComparison(weightInFeet, weightInInches));
        System.out.println("Demonstrating Weight conversion: " + demonstrateWeightConversion(1.0, WeightUnit.KILOGRAM, WeightUnit.GRAM));
        System.out.println("Demonstrating Weight addition: " + demonstrateWeightAddition(weightInFeet, weightInInches));
        System.out.println("Demonstrating Weight addition with target unit: " + demonstrateWeightAdditionWithTargetUnit(weightInFeet, weightInInches, WeightUnit.GRAM));
        System.out.println("Demonstrating Weight subtraction: " + demonstrateWeightSubtraction(weightInFeet, weightInInches));
        System.out.println("Demonstrating Weight subtraction with target unit: " + demonstrateWeightSubtractionWithTargetUnit(weightInFeet, weightInInches, WeightUnit.GRAM));
        System.out.println("Demonstrating Weight division: " + demonstrateWeightDivision(weightInFeet, weightInInches));
        System.out.println("Demonstrating Weight division with target unit: " + demonstrateWeightDivisionWithTargetUnit(weightInFeet, weightInInches, WeightUnit.GRAM));

        System.out.println("Volume Measurement");
        Quantity<VolumeUnit> vol1 = new Quantity<>(2.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> vol2 = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);
        System.out.println("Demonstrating Volume equality: " + demonstrateVolumeEquality(vol1, vol2));
        System.out.println("Demonstrating Volume comparison: " + demonstrateVolumeComparison(vol1, vol2));
        System.out.println("Demonstrating Volume conversion: " + demonstrateVolumeConversion(1.0, VolumeUnit.LITRE, VolumeUnit.MILLILITRE));
        System.out.println("Demonstrating Volume addition: " + demonstrateVolumeAddition(vol1, vol2));
        System.out.println("Demonstrating Volume addition with target unit: " + demonstrateVolumeAdditionWithTargetUnit(vol1, vol2, VolumeUnit.MILLILITRE));
        System.out.println("Demonstrating Volume subtraction: " + demonstrateVolumeSubtraction(vol1, vol2));
        System.out.println("Demonstrating Volume subtraction with target unit: " + demonstrateVolumeSubtractionWithTargetUnit(vol1, vol2, VolumeUnit.MILLILITRE));
        System.out.println("Demonstrating Volume division: " + demonstrateVolumeDivision(vol1, vol2));
        System.out.println("Demonstrating Volume division with target unit: " + demonstrateVolumeDivisionWithTargetUnit(vol1, vol2, VolumeUnit.MILLILITRE));

    }
}