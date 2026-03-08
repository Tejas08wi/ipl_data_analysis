package com.ipl.service;

import com.ipl.model.Match;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AggregationService {

    private static final Logger logger =
            LogManager.getLogger(AggregationService.class);

    // Matches per season
    public Map<Integer, Long> getMatchesPerSeason(List<Match> matches) {

        Map<Integer, Long> result =
                matches.stream()
                        .filter(m -> m.getMatchYear() != null)
                        .collect(Collectors.groupingBy(
                                Match::getMatchYear,
                                Collectors.counting()
                        ));

        logger.info("Aggregated matches per season");
        return result;
    }

    // Wins per team
    public Map<String, Long> getWinsPerTeam(List<Match> matches) {

        Map<String, Long> result =
                matches.stream()
                        .filter(m -> m.getMatchWinner() != null)
                        .collect(Collectors.groupingBy(
                                Match::getMatchWinner,
                                Collectors.counting()
                        ));

        logger.info("Aggregated wins per team");
        return result;
    }

    // Wins by type
    public Map<String, Long> getWinsByType(List<Match> matches) {

        Map<String, Long> result =
                matches.stream()
                        .filter(m -> m.getWinType() != null)
                        .collect(Collectors.groupingBy(
                                Match::getWinType,
                                Collectors.counting()
                        ));

        logger.info("Aggregated wins by type");
        return result;
    }
}