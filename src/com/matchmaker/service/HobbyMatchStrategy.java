// HobbyMatchStrategy.java
package com.matchmaker.service;

import com.matchmaker.model.User;
import java.util.HashMap;

public class HobbyMatchStrategy implements CompatibilityCalculator {
    @Override
    public int calculateMatchPercentage(User currentUser, User candidate) {
        int score = 20; // Base score

        // City bonus
        if (currentUser.getCity().equalsIgnoreCase(candidate.getCity())) {
            score += 20;
        }

        // Use HashMap to weight shared interests
        HashMap<String, Integer> interestWeights = new HashMap<>();
        for (String interest : currentUser.getInterests()) {
            interestWeights.put(interest.toLowerCase().trim(), 20);
        }

        for (String candidateInterest : candidate.getInterests()) {
            String key = candidateInterest.toLowerCase().trim();
            if (interestWeights.containsKey(key)) {
                score += interestWeights.get(key);
            }
        }

        return Math.min(score, 100);
    }
}