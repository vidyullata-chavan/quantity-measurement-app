package main.java.com.apps.quantitymeasurement;

public enum VolumeUnit implements IMeasurable {
    LITRE(1.0),
    MILLILITRE(0.001),
    GALLON(3.78541);

    private final double conversionFactor;

    VolumeUnit(double conversionFactor) {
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
