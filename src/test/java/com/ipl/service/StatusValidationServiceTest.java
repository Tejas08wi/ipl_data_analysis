package com.ipl.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

import com.ipl.model.Match;

public class StatusValidationServiceTest {

    @Test
    void shouldNormalizeStatusCorrectly() {

        Match match = new Match(
                1, 2023, 6,
                "Mumbai",
                LocalDate.now(),
                "IPL",
                "1",
                "League",
                20,
                "2023",
                "Wankhede",
                "MI",
                "MI",
                "CSK",
                "bat",
                "MI",
                10,
                null,
                "Rohit",
                "n"
        );

        StatusValidationService service = new StatusValidationService();
        service.validateStatus(Arrays.asList(match));

        assertEquals("Normal", match.getResult());
    }


    @Test
    void shouldNormalizeUpperCaseStatus() {

        Match match = new Match(
                2, 2023, 6,
                "Delhi",
                LocalDate.now(),
                "IPL",
                "2",
                "League",
                20,
                "2023",
                "Kotla",
                "DC",
                "DC",
                "RCB",
                "field",
                "RCB",
                5,
                null,
                "Virat",
                "N"
        );

        StatusValidationService service = new StatusValidationService();
        service.validateStatus(Arrays.asList(match));

        assertEquals("Normal", match.getResult());
    }


    @Test
    void shouldHandleTieStatus() {

        Match match = new Match(
                3, 2023, 6,
                "Chennai",
                LocalDate.now(),
                "IPL",
                "3",
                "League",
                20,
                "2023",
                "Chepauk",
                "CSK",
                "CSK",
                "MI",
                "bat",
                "CSK",
                null,
                null,
                "Dhoni",
                "t"
        );

        StatusValidationService service = new StatusValidationService();
        service.validateStatus(Arrays.asList(match));

        assertEquals("Tie", match.getResult());
    }


    @Test
    void shouldHandleNullStatus() {

        Match match = new Match(
                4, 2023, 6,
                "Kolkata",
                LocalDate.now(),
                "IPL",
                "4",
                "League",
                20,
                "2023",
                "Eden Gardens",
                "KKR",
                "KKR",
                "SRH",
                "bat",
                "KKR",
                15,
                null,
                "Russell",
                null
        );

        StatusValidationService service = new StatusValidationService();
        service.validateStatus(Arrays.asList(match));

        assertEquals(null, match.getResult());
    }


    @Test
    void shouldHandleUnknownStatus() {

        Match match = new Match(
                5, 2023, 6,
                "Jaipur",
                LocalDate.now(),
                "IPL",
                "5",
                "League",
                20,
                "2023",
                "Sawai Mansingh",
                "RR",
                "RR",
                "GT",
                "bat",
                "RR",
                8,
                null,
                "Buttler",
                "unknown"
        );

        StatusValidationService service = new StatusValidationService();
        service.validateStatus(Arrays.asList(match));

        assertEquals("Unknown", match.getResult());
    }
}