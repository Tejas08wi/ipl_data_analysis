package com.ipl.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ipl.model.Match;
import com.ipl.util.DateUtil;

public class DateStandardizationService {

    private static final Logger logger =
    		LogManager.getLogger(DateStandardizationService.class);

    public void standardizeDates(List<Match> matches) {

        for (Match match : matches) {

            if (match.getMatchDate() == null) {
                logger.warn("Invalid date for matchId {}", match.getMatchId());
                continue;
            }

            // Re-formatting happens automatically when saving to DB
            // Because we use LocalDate and Date.valueOf()

            logger.debug("Standardized date for matchId {} to {}",
                    match.getMatchId(),
                    DateUtil.formatToStandard(match.getMatchDate()));
        }

        logger.info("Date standardization completed for {} records", matches.size());
    }
}