package com.ipl.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.ipl.model.Match;

public class InvalidRecordServiceTest {

    @Test
    void shouldFlagInvalidRecord() {

        Match invalidMatch = new Match(
                null, 2023, 6,
                "Mumbai",
                null,
                "IPL",
                "1",
                "League",
                20,
                "2023",
                "Wankhede",
                "MI",
                null,
                "CSK",
                "bat",
                "MI",
                10,
                null,
                "Rohit",
                "Win"
        );

        List<Match> matches = Arrays.asList(invalidMatch);

        InvalidRecordService service = new InvalidRecordService();

        List<Match> valid = service.filterValidRecords(matches);

        assertEquals(0, valid.size());
        assertEquals(1, service.getInvalidRecords().size());
    }


    @Test
    void shouldAcceptValidRecord() {

        Match validMatch = new Match(
                1, 2023, 6,
                "Mumbai",
                LocalDate.of(2023,4,10),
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
                "Win"
        );

        List<Match> matches = Arrays.asList(validMatch);

        InvalidRecordService service = new InvalidRecordService();

        List<Match> valid = service.filterValidRecords(matches);

        assertEquals(1, valid.size());
        assertEquals(0, service.getInvalidRecords().size());
    }


    @Test
    void shouldHandleMixedRecords() {

        Match validMatch = new Match(
                1, 2023, 6,
                "Mumbai",
                LocalDate.of(2023,4,10),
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
                "Win"
        );

        Match invalidMatch = new Match(
                null, 2023, 6,
                "Mumbai",
                null,
                "IPL",
                "1",
                "League",
                20,
                "2023",
                "Wankhede",
                "MI",
                null,
                "CSK",
                "bat",
                "MI",
                10,
                null,
                "Rohit",
                "Win"
        );

        List<Match> matches = Arrays.asList(validMatch, invalidMatch);

        InvalidRecordService service = new InvalidRecordService();

        List<Match> valid = service.filterValidRecords(matches);

        assertEquals(1, valid.size());
        assertEquals(1, service.getInvalidRecords().size());
    }


    @Test
    void shouldHandleEmptyList() {

        InvalidRecordService service = new InvalidRecordService();

        List<Match> valid = service.filterValidRecords(Arrays.asList());

        assertEquals(0, valid.size());
        assertEquals(0, service.getInvalidRecords().size());
    }

}