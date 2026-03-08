package com.ipl.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class DateUtil {

    private static final List<DateTimeFormatter> FORMATTERS = Arrays.asList(
            DateTimeFormatter.ofPattern("dd/MM/yyyy"),
            DateTimeFormatter.ofPattern("MM/dd/yyyy"),
            DateTimeFormatter.ofPattern("dd-MM-yyyy"),  
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("dd/MMM/yy", Locale.ENGLISH),
            DateTimeFormatter.ofPattern("dd/MMM/yyyy", Locale.ENGLISH),
            DateTimeFormatter.ofPattern("MMMM dd yyyy", Locale.ENGLISH)
    );

    public static LocalDate parseDate(String dateString) {

        if (dateString == null || dateString.trim().isEmpty()) {
            return null;
        }

        dateString = dateString.trim();

        for (DateTimeFormatter formatter : FORMATTERS) {
            try {
                return LocalDate.parse(dateString, formatter);
            } catch (Exception ignored) {
            }
        }

        return null;
    }

    public static String formatToStandard(LocalDate date) {

        if (date == null) return null;

        return date.format(DateTimeFormatter.ISO_LOCAL_DATE); // yyyy-MM-dd
    }
}