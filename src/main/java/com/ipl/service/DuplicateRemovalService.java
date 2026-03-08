package com.ipl.service;

import com.ipl.model.Match;
import java.util.*;

public class DuplicateRemovalService {

    public List<Match> removeDuplicates(List<Match> rawMatches) {

        if (rawMatches == null) {
            throw new IllegalArgumentException("Match list cannot be null");
        }

        Set<Match> uniqueMatches = new LinkedHashSet<>(rawMatches);
        return new ArrayList<>(uniqueMatches);
    }
}