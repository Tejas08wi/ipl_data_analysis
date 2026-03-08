package com.ipl.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ipl.model.Match;
import com.ipl.util.TeamCodeMappingUtil;

public class TeamCodeMappingService {

    private static final Logger logger =
    		LogManager.getLogger(TeamCodeMappingService.class);

    public void mapTeamCodes(List<Match> matches) {

        for (Match match : matches) {

            match.setTeam1(
                    TeamCodeMappingUtil.mapTeam(match.getTeam1())
            );

            match.setTeam2(
                    TeamCodeMappingUtil.mapTeam(match.getTeam2())
            );

            match.setTossWinner(
                    TeamCodeMappingUtil.mapTeam(match.getTossWinner())
            );

            match.setMatchWinner(
                    TeamCodeMappingUtil.mapTeam(match.getMatchWinner())
            );
        }

        logger.info("Team code mapping completed for {} records", matches.size());
    }
}