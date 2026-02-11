package main.java.com.apps.quantitymeasurement;

public enum WeightUnit implements IMeasurable {
    KILOGRAM(1000.0),
    GRAM(1.0),
    MILLIGRAM(0.001),
    POUND(453.592),
    OUNCE(28.3495);

    private final double conversionFactor;

    WeightUnit(double conversionFactor) {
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
        return "";
    }
}
