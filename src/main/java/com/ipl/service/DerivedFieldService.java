package com.ipl.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ipl.model.Match;

public class DerivedFieldService {

    private static final Logger logger =
    		LogManager.getLogger(DerivedFieldService.class);

    public void computeDerivedFields(List<Match> matches) {

        for (Match match : matches) {

            // 1️⃣ Win Type
            if (match.getWinByRuns() != null) {
                match.setWinType("Runs");
                match.setWinMargin(match.getWinByRuns());
            } else if (match.getWinByWickets() != null) {
                match.setWinType("Wickets");
                match.setWinMargin(match.getWinByWickets());
            } else {
                match.setWinType("No Result");
                match.setWinMargin(0);
            }

            // 2️⃣ Match Year
            if (match.getMatchDate() != null) {
                match.setMatchYear(match.getMatchDate().getYear());
            }

            // 3️⃣ Super Over Flag
            match.setIsSuperOver(
                    "Tie".equalsIgnoreCase(match.getResult())
            );
        }

        logger.info("Derived fields computed for {} records",
                matches.size());
    }
}