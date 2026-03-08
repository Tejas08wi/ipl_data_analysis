package com.ipl.service;

import com.ipl.model.Match;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CategorizationServiceTest {

    private final CategorizationService service = new CategorizationService();

    @Test
    void testNailBiterCategory() {

        Match match = new Match();
        match.setWinMargin(4);
        match.setMatchYear(2010);
        match.setResult("Win");

        List<Match> matches = Arrays.asList(match);

        service.categorize(matches);

        assertEquals("Nail Biter", match.getIntensityCategory());
        assertEquals("Early Era", match.getEraCategory());
        assertEquals("Completed Match", match.getResultCategory());
    }

    @Test
    void testCompetitiveCategory() {

        Match match = new Match();
        match.setWinMargin(15);
        match.setMatchYear(2015);
        match.setResult("Completed");

        List<Match> matches = Arrays.asList(match);

        service.categorize(matches);

        assertEquals("Competitive", match.getIntensityCategory());
        assertEquals("Mid Era", match.getEraCategory());
        assertEquals("Completed Match", match.getResultCategory());
    }

    @Test
    void testDominantCategory() {

        Match match = new Match();
        match.setWinMargin(40);
        match.setMatchYear(2019);
        match.setResult("Tie");

        List<Match> matches = Arrays.asList(match);

        service.categorize(matches);

        assertEquals("Dominant", match.getIntensityCategory());
        assertEquals("Modern Era", match.getEraCategory());
        assertEquals("Close Match", match.getResultCategory());
    }

    @Test
    void testOneSidedCategory() {

        Match match = new Match();
        match.setWinMargin(80);
        match.setMatchYear(2023);
        match.setResult("Abandoned");

        List<Match> matches = Arrays.asList(match);

        service.categorize(matches);

        assertEquals("One-Sided", match.getIntensityCategory());
        assertEquals("New Era", match.getEraCategory());
        assertEquals("Interrupted", match.getResultCategory());
    }

    // Edge Case
    @Test
    void testNullValues() {

        Match match = new Match();
        match.setWinMargin(null);
        match.setMatchYear(null);
        match.setResult(null);

        List<Match> matches = Arrays.asList(match);

        service.categorize(matches);

        assertNull(match.getIntensityCategory());
        assertNull(match.getEraCategory());
        assertEquals("Interrupted", match.getResultCategory());
    }
}