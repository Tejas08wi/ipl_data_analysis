package com.ipl.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ipl.model.Match;
import com.ipl.util.TextUtil;

public class NameNormalizationService {

    private static final Logger logger =
    		LogManager.getLogger(NameNormalizationService.class);

    public void normalize(List<Match> matches) {

        if (matches == null) {
            throw new IllegalArgumentException("Match list cannot be null");
        }

        for (Match match : matches) {

            match.setCity(TextUtil.toProperCase(match.getCity()));
            match.setVenue(TextUtil.toProperCase(match.getVenue()));
            match.setTeam1(TextUtil.toProperCase(match.getTeam1()));
            match.setTeam2(TextUtil.toProperCase(match.getTeam2()));
            match.setTossWinner(TextUtil.toProperCase(match.getTossWinner()));
            match.setMatchWinner(TextUtil.toProperCase(match.getMatchWinner()));
            match.setPlayerOfMatch(TextUtil.toProperCase(match.getPlayerOfMatch()));
        }

        logger.info("Name normalization completed for {} records", matches.size());
    }
}