package com.ipl.model;

import java.time.LocalDate;
import java.util.Objects;

public class Match {

    // Fields
    private Integer matchId;
    private Integer seasonId;
    private Integer ballsPerOver;
    private String city;
    private LocalDate matchDate;
    private String eventName;
    private String matchNumber;
    private String matchType;
    private Integer overs;
    private String season;
    private String venue;
    private String tossWinner;
    private String team1;
    private String team2;
    private String tossDecision;
    private String matchWinner;
    private Integer winByRuns;
    private Integer winByWickets;
    private String playerOfMatch;
    private String result;

    private String winType;
    private Integer winMargin;
    private Integer matchYear;
    private Boolean isSuperOver;

    private String intensityCategory;
    private String eraCategory;
    private String resultCategory;

    // Default Constructor
    public Match() {
    }

    // Parameterized Constructor
    public Match(Integer matchId, Integer seasonId, Integer ballsPerOver,
                 String city, LocalDate matchDate,
                 String eventName, String matchNumber,
                 String matchType, Integer overs, String season,
                 String venue, String tossWinner,
                 String team1, String team2,
                 String tossDecision, String matchWinner,
                 Integer winByRuns, Integer winByWickets,
                 String playerOfMatch, String result) {

        this.matchId = matchId;
        this.seasonId = seasonId;
        this.ballsPerOver = ballsPerOver;
        this.city = city;
        this.matchDate = matchDate;
        this.eventName = eventName;
        this.matchNumber = matchNumber;
        this.matchType = matchType;
        this.overs = overs;
        this.season = season;
        this.venue = venue;
        this.tossWinner = tossWinner;
        this.team1 = team1;
        this.team2 = team2;
        this.tossDecision = tossDecision;
        this.matchWinner = matchWinner;
        this.winByRuns = winByRuns;
        this.winByWickets = winByWickets;
        this.playerOfMatch = playerOfMatch;
        this.result = result;
    }

    // Getters

    public Integer getMatchId() {
        return matchId;
    }

    public Integer getSeasonId() {
        return seasonId;
    }

    public Integer getBallsPerOver() {
        return ballsPerOver;
    }

    public String getCity() {
        return city;
    }

    public LocalDate getMatchDate() {
        return matchDate;
    }

    public String getEventName() {
        return eventName;
    }

    public String getMatchNumber() {
        return matchNumber;
    }

    public String getMatchType() {
        return matchType;
    }

    public Integer getOvers() {
        return overs;
    }

    public String getSeason() {
        return season;
    }

    public String getVenue() {
        return venue;
    }

    public String getTossWinner() {
        return tossWinner;
    }

    public String getTeam1() {
        return team1;
    }

    public String getTeam2() {
        return team2;
    }

    public String getTossDecision() {
        return tossDecision;
    }

    public String getMatchWinner() {
        return matchWinner;
    }

    public Integer getWinByRuns() {
        return winByRuns;
    }

    public Integer getWinByWickets() {
        return winByWickets;
    }

    public String getPlayerOfMatch() {
        return playerOfMatch;
    }

    public String getResult() {
        return result;
    }

    public String getWinType() {
        return winType;
    }

    public Integer getWinMargin() {
        return winMargin;
    }

    public Integer getMatchYear() {
        return matchYear;
    }

    public Boolean getIsSuperOver() {
        return isSuperOver;
    }

    public String getIntensityCategory() {
        return intensityCategory;
    }

    public String getEraCategory() {
        return eraCategory;
    }

    public String getResultCategory() {
        return resultCategory;
    }

    // Setters

    public void setMatchId(Integer matchId) {
        this.matchId = matchId;
    }

    public void setSeasonId(Integer seasonId) {
        this.seasonId = seasonId;
    }

    public void setBallsPerOver(Integer ballsPerOver) {
        this.ballsPerOver = ballsPerOver;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setMatchDate(LocalDate matchDate) {
        this.matchDate = matchDate;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public void setMatchNumber(String matchNumber) {
        this.matchNumber = matchNumber;
    }

    public void setMatchType(String matchType) {
        this.matchType = matchType;
    }

    public void setOvers(Integer overs) {
        this.overs = overs;
    }

    public void setSeason(String season) {
        this.season = season;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public void setTossWinner(String tossWinner) {
        this.tossWinner = tossWinner;
    }

    public void setTeam1(String team1) {
        this.team1 = team1;
    }

    public void setTeam2(String team2) {
        this.team2 = team2;
    }

    public void setTossDecision(String tossDecision) {
        this.tossDecision = tossDecision;
    }

    public void setMatchWinner(String matchWinner) {
        this.matchWinner = matchWinner;
    }

    public void setWinByRuns(Integer winByRuns) {
        this.winByRuns = winByRuns;
    }

    public void setWinByWickets(Integer winByWickets) {
        this.winByWickets = winByWickets;
    }

    public void setPlayerOfMatch(String playerOfMatch) {
        this.playerOfMatch = playerOfMatch;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public void setWinType(String winType) {
        this.winType = winType;
    }

    public void setWinMargin(Integer winMargin) {
        this.winMargin = winMargin;
    }

    public void setMatchYear(Integer matchYear) {
        this.matchYear = matchYear;
    }

    public void setIsSuperOver(Boolean isSuperOver) {
        this.isSuperOver = isSuperOver;
    }

    public void setIntensityCategory(String intensityCategory) {
        this.intensityCategory = intensityCategory;
    }

    public void setEraCategory(String eraCategory) {
        this.eraCategory = eraCategory;
    }

    public void setResultCategory(String resultCategory) {
        this.resultCategory = resultCategory;
    }

    // Duplicate removal based on matchId

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Match)) return false;
        Match match = (Match) o;
        return Objects.equals(matchId, match.matchId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matchId);
    }

    @Override
    public String toString() {
        return "Match{" +
                "matchId=" + matchId +
                ", team1='" + team1 + '\'' +
                ", team2='" + team2 + '\'' +
                ", winner='" + matchWinner + '\'' +
                '}';
    }
}