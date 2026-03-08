package com.ipl.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ipl.model.Match;
import com.ipl.util.StatusUtil;

public class StatusValidationService {

    private static final Logger logger =
    		LogManager.getLogger(StatusValidationService.class);

    public void validateStatus(List<Match> matches) {

        for (Match match : matches) {

            String original = match.getResult();

            String normalized =
                    StatusUtil.normalizeStatus(original);

            match.setResult(normalized);

            if (original != null &&
                    !original.equalsIgnoreCase(normalized)) {

                logger.debug("Status normalized: {} → {}",
                        original, normalized);
            }
        }

        logger.info("Status validation completed for {} records",
                matches.size());
    }
}