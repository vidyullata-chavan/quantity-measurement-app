package main.java.com.apps.quantitymeasurement;


import java.util.Objects;

public class QuantityMeasurementApp {

    public static class Feet {
        private final Double measurementValue;

        public Feet(Double measurementValue) {
            this.measurementValue = measurementValue;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }

            if (this == obj) {
                return true;
            }

            if (getClass() != obj.getClass()) {
                return false;
            }

            Feet feetVal = (Feet) obj;
            return Double.compare( measurementValue, feetVal.measurementValue) == 0;

        }
    }

    public static void main(String[] args) {
        System.out.println("Assuming to feet value and printing equals result:");
        Feet val1 = new Feet(10.00);
        Feet val2 = new Feet(10.00);
        System.out.println(val1.equals(val2));
    }

}