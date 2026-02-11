package main.java.com.apps.quantitymeasurement;

public interface IMeasurable {
    /**
     * Get conversion factor to the base unit
     * @return the conversion factor for target unit
     */
    public double getConversionFactor();

    /**
     * Convert value from this unit to base unit (inches)
     *
     * @param value the value in this unit
     * @return the value converted to base unit and then rounded to two decimal places
     */
    public double convertToBaseUnit(double value);

    /**
     * Convert value from base unit (inches) to target unit
     *
     * @param baseValue the value in base unit
     * @return the value converted to this unit and then rounded to two decimal places
     */
    public double convertFromBaseToTargetUnit(double baseValue);

    /**
     * @return the readable unit name
     */
    public String getUnitName();

    // main method to test IMeasurable interface
    public static void main(String[] args) {
        System.out.println("IMeasurable interface!");
    }
}
