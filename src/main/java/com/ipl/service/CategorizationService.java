package com.ipl.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ipl.model.Match;

public class CategorizationService {

    private static final Logger logger =
    		LogManager.getLogger(CategorizationService.class);

    public void categorize(List<Match> matches) {

        for (Match match : matches) {

            // 1️⃣ Intensity Category
            Integer margin = match.getWinMargin();

            if (margin != null) {

                if (margin <= 5)
                    match.setIntensityCategory("Nail Biter");
                else if (margin <= 20)
                    match.setIntensityCategory("Competitive");
                else if (margin <= 50)
                    match.setIntensityCategory("Dominant");
                else
                    match.setIntensityCategory("One-Sided");
            }

            // 2️⃣ Era Category
            Integer year = match.getMatchYear();

            if (year != null) {

                if (year <= 2012)
                    match.setEraCategory("Early Era");
                else if (year <= 2017)
                    match.setEraCategory("Mid Era");
                else if (year <= 2022)
                    match.setEraCategory("Modern Era");
                else
                    match.setEraCategory("New Era");
            }

            // 3️⃣ Result Category
            String result = match.getResult();

            if ("Win".equalsIgnoreCase(result)
                    || "Completed".equalsIgnoreCase(result))
                match.setResultCategory("Completed Match");
            else if ("Tie".equalsIgnoreCase(result))
                match.setResultCategory("Close Match");
            else
                match.setResultCategory("Interrupted");
        }

        logger.info("Categorization completed for {} records",
                matches.size());
    }
}