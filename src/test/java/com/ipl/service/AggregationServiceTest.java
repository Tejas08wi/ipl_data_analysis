package com.ipl.service;

import com.ipl.model.Match;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class AggregationServiceTest {

    private final AggregationService aggregationService = new AggregationService();

    private List<Match> createMatches() {

        Match m1 = new Match();
        m1.setMatchYear(2017);
        m1.setMatchWinner("MI");
        m1.setWinType("Runs");

        Match m2 = new Match();
        m2.setMatchYear(2017);
        m2.setMatchWinner("CSK");
        m2.setWinType("Wickets");

        Match m3 = new Match();
        m3.setMatchYear(2008);
        m3.setMatchWinner("MI");
        m3.setWinType("Runs");

        return Arrays.asList(m1, m2, m3);
    }

    @Test
    void testMatchesPerSeason() {

        Map<Integer, Long> result =
                aggregationService.getMatchesPerSeason(createMatches());

        assertEquals(2, result.get(2017));
        assertEquals(1, result.get(2008));
    }

    @Test
    void testWinsPerTeam() {

        Map<String, Long> result =
                aggregationService.getWinsPerTeam(createMatches());

        assertEquals(2, result.get("MI"));
        assertEquals(1, result.get("CSK"));
    }

    @Test
    void testWinsByType() {

        Map<String, Long> result =
                aggregationService.getWinsByType(createMatches());

        assertEquals(2, result.get("Runs"));
        assertEquals(1, result.get("Wickets"));
    }

    // Edge case
    @Test
    void testEmptyList() {

        Map<Integer, Long> result =
                aggregationService.getMatchesPerSeason(new ArrayList<>());

        assertTrue(result.isEmpty());
    }
    @Test
    void testNullValuesFiltered() {

        List<Match> matches = new ArrayList<>();

        Match m1 = new Match();
        m1.setMatchYear(2017);
        m1.setMatchWinner("MI");
        m1.setWinType("Runs");

        Match m2 = new Match();
        m2.setMatchYear(null);   // should be ignored
        m2.setMatchWinner(null); // should be ignored
        m2.setWinType(null);     // should be ignored

        matches.add(m1);
        matches.add(m2);

        Map<Integer, Long> seasonResult =
                aggregationService.getMatchesPerSeason(matches);

        Map<String, Long> teamResult =
                aggregationService.getWinsPerTeam(matches);

        Map<String, Long> typeResult =
                aggregationService.getWinsByType(matches);

        assertEquals(1, seasonResult.get(2017));
        assertEquals(1, teamResult.get("MI"));
        assertEquals(1, typeResult.get("Runs"));
    }
}