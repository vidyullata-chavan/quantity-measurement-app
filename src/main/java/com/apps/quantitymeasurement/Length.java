package main.java.com.apps.quantitymeasurement;

import main.java.com.apps.quantitymeasurement.constants.LengthUnit;

public class Length {
    private final double value;
    private final LengthUnit unit;

    public Length(double value, LengthUnit unit) {
        this.value = value;
        this.unit = unit;
    }

    /**
     * convert this length value to base unit (inches)
     * with rounding to two decimal places across all conversions and comparisons
     * @return the length value in inches, rounded to two decimal places
     */
    private double convertToBaseUnit() {
        return Math.round(this.value * this.unit.getConversionFactor() * 100.0) / 100.0;
    }

    /**
     * Compares two {@code Length} objects for equality based on their unit values
     * @param thatLength the object to compare with
     * @return {@code true} if both represents same physical distance in inches {@code false} otherwise
     */
    public boolean compare(Length thatLength) {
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
        if (unit == null || ((Length) obj).unit == null) {
            throw new IllegalArgumentException("Target unit must not be null");
        }
        Length thatLength = (Length) obj;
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
    public Length convertTo(LengthUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit must not be null");
        }
        double valueInBase = this.convertToBaseUnit();
        return new Length(convertFromBaseToTargetUnit(valueInBase, targetUnit), targetUnit);
    }

    /**
     * Adds another {@code Length} to this one
     * @param thatLength the {@code Length} to add
     * @return a new {@code Length} representing the sum in base unit
     */
    public Length add(Length thatLength) {
        if (thatLength == null) {
            throw new IllegalArgumentException("Length to add must not be null");
        }
        return addAndConvert(thatLength, LengthUnit.INCH);
    }

    /**
     * Adding length to this length with target unit specification
     * @param length the {@code Length} to add
     * @param targetUnit the unit to return the sum in
     * @return a new {@code Length} representing the sum in specified target unit
     */
    public Length add(Length length, LengthUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit must not be null");
        }
        return addAndConvert(length, targetUnit);
    }

    /**
     * Private utility method to perform addition conversion on base unit value
     * Used by add {@link #add(Length)} and {}
     * @param length the {@code Length} to add
     * @param targetUnit the unit to return the sum in
     * @return a new {@code Length} representing the sum in specified target unit
     */
    private Length addAndConvert(Length length, LengthUnit targetUnit) {
        double thisInBase = this.convertToBaseUnit();
        double thatInBase = length.convertToBaseUnit();
        double sumInBase = thisInBase + thatInBase;
        return new Length(convertFromBaseToTargetUnit(sumInBase, targetUnit), targetUnit);
    }


    /**
     * Converts a length value from the base unit (inches) to the specified target unit.
     * Contains common code from add and convertTo method to avoid duplication
     * @param lengthInInches the length value in inches to convert
     * @param targetUnit the unit to convert the length into
     * @return the converted length value in the target unit, rounded to two decimal places
     */
    private double convertFromBaseToTargetUnit(double lengthInInches, LengthUnit targetUnit) {
        return Math.round((lengthInInches / targetUnit.getConversionFactor()) * 100.0) / 100.0;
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
        Length lengthInFeet = new Length(1.0, LengthUnit.FEET);
        Length lengthInInches = new Length(12.0, LengthUnit.INCH);

        System.out.println("Comparing 1 foot and 12 inches: " + lengthInFeet.compare(lengthInInches));

        Length convertedLength = lengthInFeet.convertTo(LengthUnit.INCH);
        System.out.println("1 foot in inches: " + convertedLength);
    }
}
