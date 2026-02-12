package main.java.com.apps.quantitymeasurement;

public class Quantity<U extends IMeasurable> {
    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {
        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public U getUnit() {
        return unit;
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
     * Compares two {@code Quantity<U>} objects for equality based on their unit values
     * @param thatLength the object to compare with
     * @return {@code true} if both represents same physical distance in inches {@code false} otherwise
     */
    public boolean compare(Quantity<U> thatLength) {
        double thisInBase = this.convertToBaseUnit();
        double thatInBase = thatLength.convertToBaseUnit();
        return Double.compare(thisInBase, thatInBase) == 0;
    }

    /**
     * Checks equality between this {@code Quantity<U>} and another object
     * @param obj to compare with this {@code Quantity<U>}
     * @return {@code true} if both represent same length in base unit (inches), {@code false} otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        if (unit == null || ((Quantity<U>) obj).unit == null) {
            throw new IllegalArgumentException("Target unit must not be null");
        }
        Quantity<U> thatLength = (Quantity<U>) obj;
        return this.compare(thatLength);
    }

    @Override
    public int hashCode() {
        return Double.valueOf(convertToBaseUnit()).hashCode();
    }


    /**
     * Convert this length to the specified target unit
     * @param targetUnit the unit to convert this length into; must not be null
     * @return a new {@code Quantity<U>} representing the same physical length in {@code targetUnit}
     * with the numeric value rounded to two decimal places
     * @throws IllegalArgumentException if {@code targetUnit} is null
     */
    public Quantity<U> convertTo(U targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit must not be null");
        }
        double valueInBase = this.convertToBaseUnit();
        return new Quantity<U>(convertFromBaseToTargetUnit(valueInBase, targetUnit), targetUnit);
    }

    /**
     * Adds another {@code Quantity<U>} to this one
     * @param thatLength the {@code Quantity<U>} to add
     * @return a new {@code Quantity<U>} representing the sum in base unit
     */
    public Quantity<U> add(Quantity<U> thatLength) {
        if (thatLength == null) {
            throw new IllegalArgumentException("Quantity<U> to add must not be null");
        }
        return addAndConvert(thatLength, unit);
    }

    /**
     * Adding length to this length with target unit specification
     * @param length the {@code Quantity<U>} to add
     * @param targetUnit the unit to return the sum in
     * @return a new {@code Quantity<U>} representing the sum in specified target unit
     */
    public Quantity<U> add(Quantity<U> length, U targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit must not be null");
        }
        return addAndConvert(length, targetUnit);
    }

    /**
     * Divides another {@code Quantity<U>} to this one
     * @param thatLength the {@code Quantity<U>} to divide
     * @return a new {@code Quantity<U>} representing the division in base unit
     */
    public Quantity<U> divide(Quantity<U> thatLength) {
        if (thatLength == null) {
            throw new IllegalArgumentException("Quantity<U> to divide must not be null");
        }
        return divideAndConvert(thatLength, unit);
    }

    /**
     * Dividing length to this length with target unit specification
     * @param length the {@code Quantity<U>} to divide
     * @param targetUnit the unit to return the division in
     * @return a new {@code Quantity<U>} representing the division in specified target unit
     */
    public Quantity<U> divide(Quantity<U> length, U targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit must not be null");
        }
        return divideAndConvert(length, targetUnit);
    }

    /**
     * Subtracts another {@code Quantity<U>} to this one
     * @param thatLength the {@code Quantity<U>} to subtract
     * @return a new {@code Quantity<U>} representing the subtraction in base unit
     */
    public Quantity<U> subtract(Quantity<U> thatLength) {
        if (thatLength == null) {
            throw new IllegalArgumentException("Quantity<U> to subtract must not be null");
        }
        return subtractAndConvert(thatLength, unit);
    }

    /**
     * Subtracting length to this length with target unit specification
     * @param length the {@code Quantity<U>} to subtract
     * @param targetUnit the unit to return the subtraction in
     * @return a new {@code Quantity<U>} representing the subtraction in specified target unit
     */
    public Quantity<U> subtract(Quantity<U> length, U targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit must not be null");
        }
        return subtractAndConvert(length, targetUnit);
    }

    /**
     * Private utility method to perform addition conversion on base unit value
     * Used by add {@link Quantity<U>)} and {}
     * @param length the {@code Quantity<U>} to add
     * @param targetUnit the unit to return the sum in
     * @return a new {@code Quantity<U>} representing the sum in specified target unit
     */
    private Quantity<U> addAndConvert(Quantity<U> length, U targetUnit) {
        double thisInBase = this.convertToBaseUnit();
        double thatInBase = length.convertToBaseUnit();
        double sumInBase = thisInBase + thatInBase;
        return new Quantity<U>(convertFromBaseToTargetUnit(sumInBase, targetUnit), targetUnit);
    }

    /**
     * Private utility method to perform subtraction conversion on base unit value
     * Used by add {@link Quantity<U>)} and {}
     * @param length the {@code Quantity<U>} to add
     * @param targetUnit the unit to return the subtraction in
     * @return a new {@code Quantity<U>} representing the sum in specified target unit
     */
    private Quantity<U> subtractAndConvert(Quantity<U> length, U targetUnit) {
        double thisInBase = this.convertToBaseUnit();
        double thatInBase = length.convertToBaseUnit();
        double result = thisInBase - thatInBase;
        return new Quantity<U>(convertFromBaseToTargetUnit(result, targetUnit), targetUnit);
    }

    /**
     * Private utility method to perform division conversion on base unit value
     * Used by add {@link Quantity<U>)} and {}
     * @param length the {@code Quantity<U>} to add
     * @param targetUnit the unit to return the subtraction in
     * @return a new {@code Quantity<U>} representing the division in specified target unit
     */
    private Quantity<U> divideAndConvert(Quantity<U> length, U targetUnit) {
        double thisInBase = this.convertToBaseUnit();
        double thatInBase = length.convertToBaseUnit();
        double result = 0;
        try {
            result = thisInBase / thatInBase;
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException occurred: " + e.getMessage());
        }
        return new Quantity<U>(convertFromBaseToTargetUnit(result, targetUnit), targetUnit);
    }


    /**
     * Converts a length value from the base unit (inches) to the specified target unit.
     * Contains common code from add and convertTo method to avoid duplication
     * @param lengthInInches the length value in inches to convert
     * @param targetUnit the unit to convert the length into
     * @return the converted length value in the target unit, rounded to two decimal places
     */
    private double convertFromBaseToTargetUnit(double lengthInInches, U targetUnit) {
        return targetUnit.convertFromBaseToTargetUnit(lengthInInches);
    }

    @Override
    public String toString() {
        return "Quantity<U>{" +
                "value=" + value +
                ", unit=" + unit +
                '}';
    }

    // main method for standalone testing
    public static void main(String[] args) {
        System.out.println("Generic quantity class which supports addition, subtraction and division.");
    }
}
