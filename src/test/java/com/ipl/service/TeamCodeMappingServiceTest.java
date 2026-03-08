package com.ipl.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

import com.ipl.model.Match;

class TeamCodeMappingServiceTest {

    @Test
    void shouldMapTeamCodesCorrectly() {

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
                "RCB",
                10,
                null,
                "Rohit",
                "normal"
        );

        TeamCodeMappingService service = new TeamCodeMappingService();
        service.mapTeamCodes(Arrays.asList(match));

        assertEquals("Mumbai Indians", match.getTeam1());
        assertEquals("Chennai Super Kings", match.getTeam2());
        assertEquals("Royal Challengers Bangalore", match.getMatchWinner());
    }


    @Test
    void shouldHandleLowerCaseCodes() {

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
                "mi",
                "mi",
                "csk",
                "bat",
                "rcb",
                5,
                null,
                "Virat",
                "normal"
        );

        TeamCodeMappingService service = new TeamCodeMappingService();
        service.mapTeamCodes(Arrays.asList(match));

        assertEquals("Mumbai Indians", match.getTeam1());
        assertEquals("Chennai Super Kings", match.getTeam2());
    }


    @Test
    void shouldLeaveUnknownCodesUnchanged() {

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
                "XYZ",
                "XYZ",
                "ABC",
                "bat",
                "XYZ",
                10,
                null,
                "Dhoni",
                "normal"
        );

        TeamCodeMappingService service = new TeamCodeMappingService();
        service.mapTeamCodes(Arrays.asList(match));

        assertEquals("XYZ", match.getTeam1());
        assertEquals("ABC", match.getTeam2());
    }


    @Test
    void shouldHandleNullValues() {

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
                null,
                null,
                null,
                "bat",
                null,
                10,
                null,
                "Russell",
                "normal"
        );

        TeamCodeMappingService service = new TeamCodeMappingService();
        service.mapTeamCodes(Arrays.asList(match));

        assertEquals(null, match.getTeam1());
        assertEquals(null, match.getTeam2());
    }


    @Test
    void shouldHandleEmptyList() {

        TeamCodeMappingService service = new TeamCodeMappingService();

        service.mapTeamCodes(Arrays.asList());

        assertEquals(true, true);
    }
}