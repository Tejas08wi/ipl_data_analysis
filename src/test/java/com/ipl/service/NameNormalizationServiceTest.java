package com.ipl.service;

import com.ipl.model.Match;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NameNormalizationServiceTest {

    @Test
    void shouldNormalizeNamesProperly() {

        Match match = new Match(
                1, 2023, 6,
                "  mumbai  ",
                LocalDate.now(),
                "IPL",
                "1",
                "League",
                20,
                "2023",
                " wankhede stadium ",
                " mumbai indians ",
                " mumbai indians ",
                " chennai super kings ",
                "bat",
                " mumbai indians ",
                10,
                null,
                " rohit sharma ",
                "normal"
        );

        List<Match> matches = Arrays.asList(match);

        NameNormalizationService service = new NameNormalizationService();
        service.normalize(matches);

        assertEquals("Mumbai", match.getCity());
        assertEquals("Mumbai Indians", match.getTeam1());
        assertEquals("Wankhede Stadium", match.getVenue());
    }


    @Test
    void shouldHandleAlreadyNormalizedNames() {

        Match match = new Match(
                2, 2023, 6,
                "Mumbai",
                LocalDate.now(),
                "IPL",
                "2",
                "League",
                20,
                "2023",
                "Wankhede Stadium",
                "Mumbai Indians",
                "Mumbai Indians",
                "Chennai Super Kings",
                "bat",
                "Mumbai Indians",
                10,
                null,
                "Rohit Sharma",
                "normal"
        );

        NameNormalizationService service = new NameNormalizationService();
        service.normalize(Arrays.asList(match));

        assertEquals("Mumbai", match.getCity());
        assertEquals("Mumbai Indians", match.getTeam1());
    }


    @Test
    void shouldHandleUpperCaseNames() {

        Match match = new Match(
                3, 2023, 6,
                "MUMBAI",
                LocalDate.now(),
                "IPL",
                "3",
                "League",
                20,
                "2023",
                "WANKHEDE STADIUM",
                "MUMBAI INDIANS",
                "MUMBAI INDIANS",
                "CHENNAI SUPER KINGS",
                "bat",
                "MUMBAI INDIANS",
                10,
                null,
                "ROHIT SHARMA",
                "normal"
        );

        NameNormalizationService service = new NameNormalizationService();
        service.normalize(Arrays.asList(match));

        assertEquals("Mumbai", match.getCity());
        assertEquals("Mumbai Indians", match.getTeam1());
    }


    @Test
    void shouldHandleNullValues() {

        Match match = new Match(
                4, 2023, 6,
                null,
                LocalDate.now(),
                "IPL",
                "4",
                "League",
                20,
                "2023",
                null,
                null,
                null,
                "CSK",
                "bat",
                "CSK",
                10,
                null,
                null,
                "normal"
        );

        NameNormalizationService service = new NameNormalizationService();
        service.normalize(Arrays.asList(match));

        assertNull(match.getCity());
        assertNull(match.getTeam1());
        assertNull(match.getVenue());
    }


    @Test
    void shouldHandleEmptyList() {

        NameNormalizationService service = new NameNormalizationService();

        service.normalize(Arrays.asList());

        assertTrue(true); // ensures method runs without exception
    }
}