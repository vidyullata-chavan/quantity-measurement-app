package main.java.com.apps.quantitymeasurement.util;

public class QuantityMeasurementUtil {
    public static boolean isNumeric(Double s) {
        return s != null && !s.isNaN();
    }

    public static Double convertFeetToInches(Double feetVal) {
        return feetVal * 12;
    }

    public static Double convertInchToFeet(Double inchVal) {
        return inchVal / 12;
    }
}
