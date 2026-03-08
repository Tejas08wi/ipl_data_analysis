package com.ipl.util;

import java.util.HashMap;
import java.util.Map;

public class StatusUtil {

    private static final Map<String, String> STATUS_MAP = new HashMap<>();

    static {

        // Normal
        STATUS_MAP.put("n", "Normal");
        STATUS_MAP.put("normal", "Normal");

        // Win variants
        STATUS_MAP.put("win", "Win");
        STATUS_MAP.put("won", "Win");
        STATUS_MAP.put("winner", "Win");
        STATUS_MAP.put("victory", "Win");

        // Tie
        STATUS_MAP.put("t", "Tie");
        STATUS_MAP.put("tie", "Tie");

        // No Result
        STATUS_MAP.put("no result", "No Result");
        STATUS_MAP.put("nr", "No Result");

        // Completed
        STATUS_MAP.put("completed", "Win");
    }

    public static String normalizeStatus(String status) {

        if (status == null || status.trim().isEmpty()) {
            return null;
        }

        status = status.trim().toLowerCase();

        return STATUS_MAP.getOrDefault(
                status,
                Character.toUpperCase(status.charAt(0)) + status.substring(1)
        );
    }
}