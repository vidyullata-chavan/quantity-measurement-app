package main.java.com.apps.quantitymeasurement;

public enum LengthUnit implements IMeasurable {
    INCH(1.0),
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

    public double convertToBaseUnit(double value) {
        return Math.round(value * this.getConversionFactor() * 100.0) / 100.0;
    }

    public double convertFromBaseToTargetUnit(double baseValue) {
        return Math.round((baseValue / this.getConversionFactor()) * 100.0) / 100.0;
    }

    public String getUnitName() {
        return "INCH";
    }
}
