package com.ipl.util;

import java.util.HashMap;
import java.util.Map;

public class TeamCodeMappingUtil {

    public static final Map<String, String> TEAM_MAP = new HashMap<>();

    static {

        TEAM_MAP.put("MI", "Mumbai Indians");
        TEAM_MAP.put("CSK", "Chennai Super Kings");
        TEAM_MAP.put("RCB", "Royal Challengers Bangalore");
        TEAM_MAP.put("KKR", "Kolkata Knight Riders");
        TEAM_MAP.put("SRH", "Sunrisers Hyderabad");
        TEAM_MAP.put("DC", "Delhi Capitals");
        TEAM_MAP.put("PBKS", "Punjab Kings");
        TEAM_MAP.put("GT", "Gujarat Titans");
        TEAM_MAP.put("LSG", "Lucknow Super Giants");
        TEAM_MAP.put("RR", "Rajasthan Royals");
        TEAM_MAP.put("RPS", "Rising Pune Supergiants");
    }

    public static String mapTeam(String code) {

        if (code == null) return null;

        code = code.trim().toUpperCase();

        return TEAM_MAP.getOrDefault(code, code);
    }
}