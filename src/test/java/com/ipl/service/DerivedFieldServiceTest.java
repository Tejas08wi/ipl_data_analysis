package com.ipl.service;

import com.ipl.model.Match;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DerivedFieldServiceTest {

    private final DerivedFieldService service = new DerivedFieldService();

    @Test
    void testWinByRuns() {

        Match match = new Match();
        match.setWinByRuns(25);
        match.setWinByWickets(null);
        match.setMatchDate(LocalDate.of(2017, 4, 5));
        match.setResult("Normal");

        List<Match> matches = Arrays.asList(match);

        service.computeDerivedFields(matches);

        assertEquals("Runs", match.getWinType());
        assertEquals(25, match.getWinMargin());
        assertEquals(2017, match.getMatchYear());
        assertFalse(match.getIsSuperOver());
    }

    @Test
    void testWinByWickets() {

        Match match = new Match();
        match.setWinByRuns(null);
        match.setWinByWickets(6);
        match.setMatchDate(LocalDate.of(2018, 4, 5));
        match.setResult("Normal");

        List<Match> matches = Arrays.asList(match);

        service.computeDerivedFields(matches);

        assertEquals("Wickets", match.getWinType());
        assertEquals(6, match.getWinMargin());
        assertEquals(2018, match.getMatchYear());
        assertFalse(match.getIsSuperOver());
    }

    @Test
    void testNoResult() {

        Match match = new Match();
        match.setWinByRuns(null);
        match.setWinByWickets(null);
        match.setMatchDate(LocalDate.of(2019, 4, 5));
        match.setResult("Normal");

        List<Match> matches = Arrays.asList(match);

        service.computeDerivedFields(matches);

        assertEquals("No Result", match.getWinType());
        assertEquals(0, match.getWinMargin());
        assertEquals(2019, match.getMatchYear());
    }

    @Test
    void testSuperOverFlag() {

        Match match = new Match();
        match.setWinByRuns(10);
        match.setMatchDate(LocalDate.of(2020, 4, 5));
        match.setResult("Tie");

        List<Match> matches = Arrays.asList(match);

        service.computeDerivedFields(matches);

        assertTrue(match.getIsSuperOver());
    }
    @Test
    void testNullResult() {

        Match match = new Match();
        match.setWinByRuns(15);
        match.setResult(null);

        List<Match> matches = Arrays.asList(match);

        service.computeDerivedFields(matches);

        assertFalse(match.getIsSuperOver());
    }
    @Test
    void testNullMatchDate() {

        Match match = new Match();
        match.setWinByRuns(10);
        match.setMatchDate(null);

        List<Match> matches = Arrays.asList(match);

        service.computeDerivedFields(matches);

        assertNull(match.getMatchYear());
    }
}