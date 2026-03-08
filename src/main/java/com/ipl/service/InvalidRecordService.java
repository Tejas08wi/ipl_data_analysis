package com.ipl.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ipl.model.Match;

public class InvalidRecordService {

    private static final Logger logger =
    		LogManager.getLogger(InvalidRecordService.class);

    private final List<Match> invalidRecords = new ArrayList<>();

    public List<Match> filterValidRecords(List<Match> matches) {

        List<Match> validRecords = new ArrayList<>();

        for (Match match : matches) {

            if (isInvalid(match)) {
                invalidRecords.add(match);
                logger.warn("Invalid record flagged: matchId={}",
                        match.getMatchId());
            } else {
                validRecords.add(match);
            }
        }

        logger.info("Invalid Records Count: {}", invalidRecords.size());

        return validRecords;
    }

    private boolean isInvalid(Match match) {

        if (match.getMatchId() == null)
            return true;

        if (match.getTeam1() == null || match.getTeam2() == null)
            return true;

        if (match.getMatchDate() == null)
            return true;
        

        if (match.getOvers() != null && match.getOvers() <= 0)
            return true;
        
        

        return false;
    }

    public List<Match> getInvalidRecords() {
        return invalidRecords;
    }
}