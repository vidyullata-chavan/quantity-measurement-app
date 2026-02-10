package main.java.com.apps.quantitymeasurement;

import main.java.com.apps.quantitymeasurement.constants.WeightUnit;

public class Weight {
    private final double value;
    private final WeightUnit unit;

    public Weight(double value, WeightUnit unit) {
        this.value = value;
        this.unit = unit;
    }

    /**
     * convert this length value to base unit (inches)
     * with rounding to two decimal places across all conversions and comparisons
     * @return the length value in inches, rounded to two decimal places
     */
    private double convertToBaseUnit() {
        return this.unit.convertToBaseUnit(this.value);
    }

    /**
     * Compares two {@code Length} objects for equality based on their unit values
     * @param thatLength the object to compare with
     * @return {@code true} if both represents same physical distance in inches {@code false} otherwise
     */
    public boolean compare(Weight thatLength) {
        double thisInBase = this.convertToBaseUnit();
        double thatInBase = thatLength.convertToBaseUnit();
        return Double.compare(thisInBase, thatInBase) == 0;
    }

    /**
     * Checks equality between this {@code Length} and another object
     * @param obj to compare with this {@code Length}
     * @return {@code true} if both represent same length in base unit (inches), {@code false} otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (unit == null || ((Weight) obj).unit == null) {
            throw new IllegalArgumentException("Target unit must not be null");
        }
        Weight thatLength = (Weight) obj;
        return this.compare(thatLength);
    }

    @Override
    public int hashCode() {
        return Double.valueOf(convertToBaseUnit()).hashCode();
    }


    /**
     * Convert this length to the specified target unit
     * @param targetUnit the unit to convert this length into; must not be null
     * @return a new {@code Length} representing the same physical length in {@code targetUnit}
     * with the numeric value rounded to two decimal places
     * @throws IllegalArgumentException if {@code targetUnit} is null
     */
    public Weight convertTo(WeightUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit must not be null");
        }
        double valueInBase = this.convertToBaseUnit();
        return new Weight(convertFromBaseToTargetUnit(valueInBase, targetUnit), targetUnit);
    }

    /**
     * Adds another {@code Length} to this one
     * @param thatLength the {@code Length} to add
     * @return a new {@code Length} representing the sum in base unit
     */
    public Weight add(Weight thatLength) {
        if (thatLength == null) {
            throw new IllegalArgumentException("Length to add must not be null");
        }
        return addAndConvert(thatLength, WeightUnit.KILOGRAM);
    }

    /**
     * Adding length to this length with target unit specification
     * @param length the {@code Length} to add
     * @param targetUnit the unit to return the sum in
     * @return a new {@code Length} representing the sum in specified target unit
     */
    public Weight add(Weight length, WeightUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit must not be null");
        }
        return addAndConvert(length, targetUnit);
    }

    /**
     * Private utility method to perform addition conversion on base unit value
     * Used by add {@link #add(Weight)} and {}
     * @param length the {@code Length} to add
     * @param targetUnit the unit to return the sum in
     * @return a new {@code Length} representing the sum in specified target unit
     */
    private Weight addAndConvert(Weight length, WeightUnit targetUnit) {
        double thisInBase = this.convertToBaseUnit();
        double thatInBase = length.convertToBaseUnit();
        double sumInBase = thisInBase + thatInBase;
        return new Weight(convertFromBaseToTargetUnit(sumInBase, targetUnit), targetUnit);
    }


    /**
     * Converts a length value from the base unit (inches) to the specified target unit.
     * Contains common code from add and convertTo method to avoid duplication
     * @param lengthInInches the length value in inches to convert
     * @param targetUnit the unit to convert the length into
     * @return the converted length value in the target unit, rounded to two decimal places
     */
    private double convertFromBaseToTargetUnit(double lengthInInches, WeightUnit targetUnit) {
        return targetUnit.convertFromBaseToTargetUnit(lengthInInches);
    }

    @Override
    public String toString() {
        return "Length{" +
                "value=" + value +
                ", unit=" + unit +
                '}';
    }

    // main method for standalone testing
    public static void main(String[] args) {
        Weight lengthInFeet = new Weight(1.0, WeightUnit.KILOGRAM);
        Weight lengthInInches = new Weight(1000.0, WeightUnit.GRAM);

        System.out.println("Comparing 1 kg and 100 gram: " + lengthInFeet.compare(lengthInInches));

        Weight convertedLength = lengthInFeet.convertTo(WeightUnit.GRAM);
        System.out.println("1 kg in grams: " + convertedLength);
    }
}
