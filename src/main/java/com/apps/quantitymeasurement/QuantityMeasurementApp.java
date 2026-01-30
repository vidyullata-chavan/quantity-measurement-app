package main.java.com.apps.quantitymeasurement;

import main.java.com.apps.quantitymeasurement.constants.LengthUnit;

public class QuantityMeasurementApp {

    public static boolean demonstrateLengthEquality(Length length1, Length length2) {
        return length1.equals(length2);
    }

    public static void demonstrateFeetEquality() {
        String result = demonstrateLengthEquality(
            new Length(1.0, LengthUnit.FEET),
            new Length(12.0, LengthUnit.INCHES)
        ) ? "True" : "False";
        System.out.println("Printing feet equality result:" + result);
    }

    public static void demonstrateInchesEquality() {
        String result = demonstrateLengthEquality(
                new Length(10.00, LengthUnit.INCHES),
                new Length(10.00, LengthUnit.INCHES)
        ) ? "True" : "False";
        System.out.println("Printing inches equality result:" + result);
    }

    public static void demonstrateFeetInchesComparison() {
        String result = demonstrateLengthEquality(
                new Length(1.00, LengthUnit.FEET),
                new Length(12.00, LengthUnit.INCHES)
        ) ? "True" : "False";
        System.out.println("Printing feet and inches comparison:" + result);

//        Length feetVal = new Length(1.00, LengthUnit.FEET);
//        Length inchVal = new Length(12.00, LengthUnit.INCHES);
//        System.out.println("Printing feet and inches comparison:" + feetVal.compare(inchVal));
    }

    public static void main(String[] args) {
        demonstrateFeetEquality();
        demonstrateInchesEquality();
        demonstrateFeetInchesComparison();
    }
}