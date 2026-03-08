package com.ipl.service;

import com.ipl.model.Match;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NumericValidationServiceTest {

    @Test
    void shouldInvalidateNegativeValues() {

        Match match = new Match(
                1, 2023, 20,
                "Mumbai",
                LocalDate.now(),
                "IPL",
                "1",
                "League",
                -5,
                "2023",
                "Wankhede",
                "MI",
                "MI",
                "CSK",
                "bat",
                "MI",
                -10,
                -2,
                "Rohit",
                "normal"
        );

        List<Match> matches = Arrays.asList(match);

        NumericValidationService service = new NumericValidationService();
        service.validate(matches);

        assertNull(match.getOvers());
        assertNull(match.getWinByRuns());
        assertNull(match.getWinByWickets());
    }


    @Test
    void shouldKeepValidValues() {

        Match match = new Match(
                2, 2023, 20,
                "Mumbai",
                LocalDate.now(),
                "IPL",
                "2",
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
                5,
                "Rohit",
                "normal"
        );

        NumericValidationService service = new NumericValidationService();
        service.validate(Arrays.asList(match));

        assertEquals(20, match.getOvers());
        assertEquals(10, match.getWinByRuns());
        assertEquals(5, match.getWinByWickets());
    }


    @Test
    void shouldHandleMixedValues() {

        Match match = new Match(
                3, 2023, 20,
                "Delhi",
                LocalDate.now(),
                "IPL",
                "3",
                "League",
                -1,
                "2023",
                "Kotla",
                "DC",
                "DC",
                "RCB",
                "field",
                "RCB",
                15,
                -3,
                "Virat",
                "normal"
        );

        NumericValidationService service = new NumericValidationService();
        service.validate(Arrays.asList(match));

        assertNull(match.getOvers());
        assertEquals(15, match.getWinByRuns());
        assertNull(match.getWinByWickets());
    }


    @Test
    void shouldHandleZeroValues() {

        Match match = new Match(
                4, 2023, 20,
                "Chennai",
                LocalDate.now(),
                "IPL",
                "4",
                "League",
                0,
                "2023",
                "Chepauk",
                "CSK",
                "CSK",
                "MI",
                "bat",
                "CSK",
                0,
                0,
                "Dhoni",
                "normal"
        );

        NumericValidationService service = new NumericValidationService();
        service.validate(Arrays.asList(match));

        assertEquals(0, match.getOvers());
        assertEquals(0, match.getWinByRuns());
        assertEquals(0, match.getWinByWickets());
    }


    @Test
    void shouldHandleEmptyList() {

        NumericValidationService service = new NumericValidationService();

        service.validate(Arrays.asList());

        assertTrue(true);
    }
}