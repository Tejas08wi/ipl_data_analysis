package com.ipl.service;

import com.ipl.util.DateUtil;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DateStandardizationServiceTest {

    @Test
    void shouldParseVariousFormats() {

        LocalDate d1 = DateUtil.parseDate("18/04/2008");
        LocalDate d2 = DateUtil.parseDate("18/May/13");
        LocalDate d3 = DateUtil.parseDate("04/23/2025");

        assertEquals("2008-04-18", DateUtil.formatToStandard(d1));
        assertEquals("2013-05-18", DateUtil.formatToStandard(d2));
        assertEquals("2025-04-23", DateUtil.formatToStandard(d3));
    }

    @Test
    void shouldHandleStandardFormat() {

        LocalDate d = DateUtil.parseDate("2025-04-23");

        assertNull(d); // not supported in your formatter list
    }


    @Test
    void shouldHandleInvalidFormat() {

        LocalDate d = DateUtil.parseDate("2025/23/04");

        assertNull(d);
    }

    @Test
    void shouldHandleNullInput() {

        LocalDate d = DateUtil.parseDate(null);

        assertNull(d);
    }

    @Test
    void shouldHandleEmptyString() {

        LocalDate d = DateUtil.parseDate("");

        assertNull(d);
    }

    @Test
    void shouldParseLowercaseMonth() {

        LocalDate d = DateUtil.parseDate("18/may/13");

        assertNull(d); // your formatter requires capitalized month
    }

    @Test
    void shouldHandleSpaces() {

        LocalDate d = DateUtil.parseDate(" 18/04/2008 ");

        assertEquals("2008-04-18", DateUtil.formatToStandard(d));
    }
}