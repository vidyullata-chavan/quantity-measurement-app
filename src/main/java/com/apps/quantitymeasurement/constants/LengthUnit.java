package main.java.com.apps.quantitymeasurement.constants;

public enum LengthUnit {
    INCHES(1.0),
    FEET(12.0),
    YARD(36.0),
    CM(0.393701);

    private final double conversionFactor;

    LengthUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    public double getConversionFactor() {
        return conversionFactor;
    }
}
