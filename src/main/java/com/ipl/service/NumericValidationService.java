package com.ipl.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ipl.model.Match;

public class NumericValidationService {

    private static final Logger logger =
    		LogManager.getLogger(NumericValidationService.class);

    public void validate(List<Match> matches) {

        for (Match match : matches) {

            // Validate overs
            if (match.getOvers() != null && match.getOvers() < 0) {
                logger.warn("Invalid overs for matchId {}", match.getMatchId());
                match.setOvers(null);
            }

            // Validate balls per over (IPL always uses 6 balls)
            if (match.getBallsPerOver() != null && match.getBallsPerOver() != 6) {
                logger.warn("Invalid ballsPerOver for matchId {}", match.getMatchId());
                match.setBallsPerOver(null);
            }

            // Validate win_by_runs
            if (match.getWinByRuns() != null && match.getWinByRuns() < 0) {
                logger.warn("Invalid winByRuns for matchId {}", match.getMatchId());
                match.setWinByRuns(null);
            }

            // Validate win_by_wickets
            if (match.getWinByWickets() != null && match.getWinByWickets() < 0) {
                logger.warn("Invalid winByWickets for matchId {}", match.getMatchId());
                match.setWinByWickets(null);
            }
        }

        logger.info("Numeric validation completed for {} records", matches.size());
    }
}