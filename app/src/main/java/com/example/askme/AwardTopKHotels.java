package com.example.askme;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Ranks hotels by review sentiment and returns the top k hotel IDs.
 */
public final class AwardTopKHotels {

    private static final int POSITIVE_WEIGHT = 3;
    private static final int NEGATIVE_WEIGHT = -1;

    private AwardTopKHotels() {
    }

    public static List<Integer> awardTopKHotels(
            String positiveKeywords,
            String negativeKeywords,
            int[] hotelIds,
            String[] reviews,
            int k) {

        Set<String> positive = toKeywordSet(positiveKeywords);
        Set<String> negative = toKeywordSet(negativeKeywords);
        Map<Integer, Integer> scores = new HashMap<>();

        for (int i = 0; i < reviews.length; i++) {
            int hotelId = hotelIds[i];
            int reviewScore = scoreReview(reviews[i], positive, negative);
            scores.merge(hotelId, reviewScore, Integer::sum);
        }

        List<Integer> rankedHotels = new ArrayList<>(scores.keySet());
        rankedHotels.sort((a, b) -> {
            int scoreCompare = Integer.compare(scores.get(b), scores.get(a));
            return scoreCompare != 0 ? scoreCompare : Integer.compare(a, b);
        });

        return rankedHotels.subList(0, Math.min(k, rankedHotels.size()));
    }

    private static Set<String> toKeywordSet(String keywords) {
        if (keywords == null || keywords.isEmpty()) {
            return Collections.emptySet();
        }
        return new HashSet<>(Arrays.asList(keywords.split("\\s+")));
    }

    private static int scoreReview(String review, Set<String> positive, Set<String> negative) {
        int score = 0;
        for (String token : review.split("\\s+")) {
            String word = normalizeWord(token);
            if (word.isEmpty()) {
                continue;
            }
            if (positive.contains(word)) {
                score += POSITIVE_WEIGHT;
            }
            if (negative.contains(word)) {
                score += NEGATIVE_WEIGHT;
            }
        }
        return score;
    }

    private static String normalizeWord(String token) {
        return token.replaceAll("[^a-zA-Z]", "").toLowerCase();
    }
}
