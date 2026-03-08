package com.ipl.service;

import com.ipl.model.Match;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DuplicateRemovalServiceTest {

    @Test
    void shouldRemoveDuplicateMatches() {

        Match m1 = new Match(
                1, 2023, 6,
                "Mumbai",
                LocalDate.of(2023, 4, 10),
                "IPL 2023", "Match 1",
                "League", 20, "2023",
                "Wankhede",
                "MI",
                "MI", "CSK",
                "bat",
                "MI",
                10, null,
                "Rohit Sharma",
                "normal"
        );

        Match m2 = new Match(
                1, 2023, 6,
                "Mumbai",
                LocalDate.of(2023, 4, 10),
                "IPL 2023", "Match 1",
                "League", 20, "2023",
                "Wankhede",
                "MI",
                "MI", "CSK",
                "bat",
                "MI",
                10, null,
                "Rohit Sharma",
                "normal"
        );

        DuplicateRemovalService service = new DuplicateRemovalService();

        List<Match> result =
                service.removeDuplicates(Arrays.asList(m1, m2));

        assertEquals(1, result.size());
    }


    @Test
    void shouldNotRemoveIfNoDuplicates() {

        Match m1 = new Match(
                1, 2023, 6,
                "Mumbai",
                LocalDate.now(),
                "IPL 2023", "Match 1",
                "League", 20, "2023",
                "Wankhede",
                "MI",
                "MI", "CSK",
                "bat",
                "MI",
                10, null,
                "Rohit Sharma",
                "normal"
        );

        Match m2 = new Match(
                2, 2023, 6,
                "Delhi",
                LocalDate.now(),
                "IPL 2023", "Match 2",
                "League", 20, "2023",
                "Kotla",
                "DC",
                "DC", "RCB",
                "field",
                "RCB",
                null, 5,
                "Virat Kohli",
                "normal"
        );

        DuplicateRemovalService service = new DuplicateRemovalService();

        List<Match> result =
                service.removeDuplicates(Arrays.asList(m1, m2));

        assertEquals(2, result.size());
    }


    @Test
    void shouldThrowExceptionIfNullList() {

        DuplicateRemovalService service = new DuplicateRemovalService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.removeDuplicates(null);
        });
    }


    @Test
    void shouldHandleEmptyList() {

        DuplicateRemovalService service = new DuplicateRemovalService();

        List<Match> result =
                service.removeDuplicates(Arrays.asList());

        assertEquals(0, result.size());
    }


    @Test
    void shouldRemoveMultipleDuplicates() {

        Match m1 = new Match(
                1, 2023, 6,
                "Mumbai",
                LocalDate.now(),
                "IPL 2023", "Match 1",
                "League", 20, "2023",
                "Wankhede",
                "MI",
                "MI", "CSK",
                "bat",
                "MI",
                10, null,
                "Rohit Sharma",
                "normal"
        );

        Match m2 = m1;
        Match m3 = m1;

        DuplicateRemovalService service = new DuplicateRemovalService();

        List<Match> result =
                service.removeDuplicates(Arrays.asList(m1, m2, m3));

        assertEquals(1, result.size());
    }


    @Test
    void shouldRemoveDuplicatesBasedOnMatchId() {

        Match m1 = new Match(
                5, 2023, 6,
                "Delhi",
                LocalDate.now(),
                "IPL 2023", "Match 5",
                "League", 20, "2023",
                "Kotla",
                "DC",
                "DC", "RCB",
                "field",
                "RCB",
                null, 5,
                "Virat Kohli",
                "normal"
        );

        Match m2 = new Match(
                5, 2023, 6,
                "Delhi",
                LocalDate.now(),
                "IPL 2023", "Match 5",
                "League", 20, "2023",
                "Kotla",
                "DC",
                "DC", "RCB",
                "field",
                "RCB",
                null, 5,
                "Virat Kohli",
                "normal"
        );

        DuplicateRemovalService service = new DuplicateRemovalService();

        List<Match> result =
                service.removeDuplicates(Arrays.asList(m1, m2));

        assertEquals(1, result.size());
    }


    @Test
    void shouldHandleSingleMatch() {

        Match m1 = new Match(
                10, 2023, 6,
                "Chennai",
                LocalDate.now(),
                "IPL 2023", "Match 10",
                "League", 20, "2023",
                "Chepauk",
                "CSK",
                "CSK", "MI",
                "bat",
                "CSK",
                20, null,
                "MS Dhoni",
                "normal"
        );

        DuplicateRemovalService service = new DuplicateRemovalService();

        List<Match> result =
                service.removeDuplicates(Arrays.asList(m1));

        assertEquals(1, result.size());
    }
}