package main.java.com.apps.quantitymeasurement;

import java.util.Objects;

import static main.java.com.apps.quantitymeasurement.util.QuantityMeasurementUtil.convertFeetToInches;
import static main.java.com.apps.quantitymeasurement.util.QuantityMeasurementUtil.isNumeric;

public class QuantityMeasurementApp {

    public static class Feet {
        private final Double value;

        public Feet(Double value) {
            if (!isNumeric(value)) {
                System.out.println("Value is not numeric.");
            }
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Feet feetVal = (Feet) obj;
            return Double.compare( value, feetVal.value) == 0;
        }
    }

    public static class Inches {
        private final Double value;
        public Inches(Double value) {
            if (!isNumeric(value)) {
                System.out.println("Value is not numeric.");
            }
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }


            if (getClass() != obj.getClass() && obj.getClass() != Feet.class) {
                return false;
            }

            if(obj.getClass() == Feet.class) {
                double v = ((Feet) obj).value * 12;
                return Double.compare(value, v) == 0;
            }
            Inches inchValObj = (Inches) obj;
            return Double.compare( value, inchValObj.value) == 0;
        }
    }

    public static void demonstrateFeetEquality() {
        System.out.println("Assuming two values for feet comparison.");
        Feet ftVal1 = new Feet(10.00);
        String ftVal2 = "Testing";
        System.out.println("Printing feet equality result:");
        System.out.println(ftVal1.equals(ftVal2));
    }

    public static void demonstrateInchesEquality() {
        System.out.println("Assuming two values for inch comparison.");
        Inches inchVal1 = new Inches(10.00);
        String inchVal2 = "Testing";
        System.out.println("Printing inches equality result:");
        System.out.println(inchVal1.equals(inchVal2));
    }

    public static void main(String[] args) {
        demonstrateFeetEquality();
        demonstrateInchesEquality();
    }

}