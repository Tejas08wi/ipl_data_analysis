package com.ipl.util;

public class NumericUtil {

    public static Integer parseInteger(String value) {

        if (value == null) {
            return null;
        }

        value = value.trim();

        if (value.isEmpty()
                || value.equalsIgnoreCase("unknown")
                || value.equalsIgnoreCase("na")
                || value.equals("-")) {
            return null;
        }

        try {
            // handle 20.0 type values
            if (value.contains(".")) {
                return (int) Double.parseDouble(value);
            }

            return Integer.parseInt(value);

        } catch (NumberFormatException e) {
            return null;
        }
    }
}