package com.ipl.repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.ipl.exception.DataProcessingException;
import com.ipl.model.Match;
import com.ipl.util.ConfigLoader;
import com.ipl.util.DateUtil;
import com.ipl.util.NumericUtil;

public class MatchRepository {

    private static final String URL =
            ConfigLoader.getProperty("db.url");

    private static final String USER =
            ConfigLoader.getProperty("db.username");

    private static final String PASSWORD =
            ConfigLoader.getProperty("db.password");


    // ---------------- FETCH RAW MATCHES ----------------

    public List<Match> fetchAllMatches() {

        List<Match> matches = new ArrayList<>();
        String query = "SELECT * FROM matches_raw";

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {

                LocalDate parsedDate =
                        DateUtil.parseDate(rs.getString("match_date"));

                Integer matchId =
                        NumericUtil.parseInteger(rs.getString("match_id"));

                if (matchId == null) {
                    continue;
                }

                Integer seasonId =
                        NumericUtil.parseInteger(rs.getString("season_id"));

                Integer ballsPerOver =
                        NumericUtil.parseInteger(rs.getString("balls_per_over"));

                Integer overs =
                        NumericUtil.parseInteger(rs.getString("overs"));

                Integer winByRuns =
                        NumericUtil.parseInteger(rs.getString("win_by_runs"));

                Integer winByWickets =
                        NumericUtil.parseInteger(rs.getString("win_by_wickets"));

                Match match = new Match(
                        matchId,
                        seasonId,
                        ballsPerOver,
                        rs.getString("city"),
                        parsedDate,
                        rs.getString("event_name"),
                        rs.getString("match_number"),
                        rs.getString("match_type"),
                        overs,
                        rs.getString("season"),
                        rs.getString("venue"),
                        rs.getString("toss_winner"),
                        rs.getString("team1"),
                        rs.getString("team2"),
                        rs.getString("toss_decision"),
                        rs.getString("match_winner"),
                        winByRuns,
                        winByWickets,
                        rs.getString("player_of_match"),
                        rs.getString("result")
                );

                matches.add(match);
            }

        } catch (SQLException e) {
            throw new DataProcessingException(
                    "Error fetching matches from DB", e);
        }

        return matches;
    }

    // ---------------- CLEAR CLEANED TABLE ----------------

    public void clearCleanedTable() {

        String query = "TRUNCATE TABLE matches_cleaned";

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = connection.createStatement()) {

            stmt.execute(query);

        } catch (SQLException e) {
            throw new DataProcessingException(
                    "Error clearing cleaned table", e);
        }
    }

    // ---------------- SAVE CLEANED MATCHES ----------------

    public void saveCleanedMatches(List<Match> matches) {
    	if (matches == null || matches.isEmpty()) {
    	    System.out.println("No match data found. Skipping insert.");
    	    return;
    	}

        String insertQuery = "INSERT INTO matches_cleaned (" +
                "match_id, season_id, balls_per_over, city, match_date, " +
                "event_name, match_number, match_type, overs, season, venue, " +
                "toss_winner, team1, team2, toss_decision, match_winner, " +
                "win_by_runs, win_by_wickets, player_of_match, result, " +
                "win_type, win_margin, match_year, is_super_over, " +
                "intensity_category, era_category, result_category" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection connection = null;

        try {

            connection = DriverManager.getConnection(URL, USER, PASSWORD);

            connection.setAutoCommit(false);

            try (PreparedStatement ps =
                         connection.prepareStatement(insertQuery)) {

                for (Match match : matches) {

                    ps.setObject(1, match.getMatchId());
                    ps.setObject(2, match.getSeasonId());
                    ps.setObject(3, match.getBallsPerOver());
                    ps.setString(4, match.getCity());

                    if (match.getMatchDate() != null)
                        ps.setDate(5, Date.valueOf(match.getMatchDate()));
                    else
                        ps.setNull(5, Types.DATE);

                    ps.setString(6, match.getEventName());
                    ps.setString(7, match.getMatchNumber());
                    ps.setString(8, match.getMatchType());
                    ps.setObject(9, match.getOvers());
                    ps.setString(10, match.getSeason());
                    ps.setString(11, match.getVenue());
                    ps.setString(12, match.getTossWinner());
                    ps.setString(13, match.getTeam1());
                    ps.setString(14, match.getTeam2());
                    ps.setString(15, match.getTossDecision());
                    ps.setString(16, match.getMatchWinner());
                    ps.setObject(17, match.getWinByRuns());
                    ps.setObject(18, match.getWinByWickets());
                    ps.setString(19, match.getPlayerOfMatch());
                    ps.setString(20, match.getResult());

                    ps.setString(21, match.getWinType());
                    ps.setObject(22, match.getWinMargin());
                    ps.setObject(23, match.getMatchYear());
                    ps.setObject(24, match.getIsSuperOver());

                    ps.setString(25, match.getIntensityCategory());
                    ps.setString(26, match.getEraCategory());
                    ps.setString(27, match.getResultCategory());

                    ps.addBatch();
                }

                ps.executeBatch();

                connection.commit();
            }

        } catch (SQLException e) {

            try {
                if (connection != null) {
                    connection.rollback();
                }
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }

            throw new DataProcessingException(
                    "Error saving cleaned matches", e);

        } finally {

            try {
                if (connection != null) {
                    connection.setAutoCommit(true);
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}