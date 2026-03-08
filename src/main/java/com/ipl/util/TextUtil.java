package com.ipl.util;

public class TextUtil {

    public static String toProperCase(String input) {

        if (input == null || input.trim().isEmpty()) {
            return null;
        }

        input = input.trim().toLowerCase();

        StringBuilder result = new StringBuilder();

        for (String word : input.split("\\s+")) {
            if (word.length() > 0) {
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1))
                      .append(" ");
            }
        }

        return result.toString().trim();
    }
}