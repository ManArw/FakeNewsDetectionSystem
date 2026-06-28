package com.fakenews.detector.service;

import com.fakenews.detector.model.AnalysisResult;
import com.fakenews.detector.model.News;
import com.fakenews.detector.util.Utility;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DetectionEngine {

    public AnalysisResult analyze(News news, SourceManager sourceManager, KeywordManager keywordManager) {
        int score = 50; // Start at base neutral score of 50
        List<String> reasons = new ArrayList<>();

        if (news == null) {
            return new AnalysisResult("unknown", null, "Suspicious", 50, 50, List.of("No news data provided"));
        }

        String title = news.getTitle() != null ? news.getTitle() : "";
        String content = news.getContent() != null ? news.getContent() : "";
        String source = news.getTrustedSource() != null ? news.getTrustedSource().trim() : "";
        String url = news.getUrl() != null ? news.getUrl().trim() : "";
        String journalist = news.getJournalistName() != null ? news.getJournalistName().trim() : "";
        String date = news.getPublicationDate() != null ? news.getPublicationDate().trim() : "";

        // 1. Source verification
        if (!source.isEmpty()) {
            if (sourceManager.isTrustedSource(source)) {
                score -= 25;
                reasons.add("News source matches the trusted news publications list (-25). Source: " + source);
            } else {
                score += 15;
                reasons.add("News source '" + source + "' is unverified or not in the trusted list (+15).");
            }
        } else {
            score += 15;
            reasons.add("No specific news source publication was attributed (+15).");
        }

        // 2. Headline case check
        if (Utility.isAllCaps(title)) {
            score += 15;
            reasons.add("Headline is written in ALL CAPS, indicating sensationalism/clickbait style (+15).");
        }

        // 3. Exclamation checks
        int titleExcl = Utility.countExclamations(title);
        int contentExcl = Utility.countExclamations(content);
        if (titleExcl > 1 || contentExcl > 3) {
            score += 10;
            reasons.add("Excessive exclamation marks found (Title: " + titleExcl + ", Content: " + contentExcl + ") (+10).");
        }

        // 4. Repeated punctuation
        if (Utility.hasRepeatedPunctuation(title) || Utility.hasRepeatedPunctuation(content)) {
            score += 10;
            reasons.add("Repeated punctuation indicators (e.g. '!!', '???', '...') are present in the text (+10).");
        }

        // 5. Excessive Emojis
        int totalEmojis = Utility.countEmojis(title) + Utility.countEmojis(content);
        if (totalEmojis > 2) {
            score += 10;
            reasons.add("Excessive emojis detected (" + totalEmojis + "), typical in viral fake news forwards (+10).");
        }

        // 6. Suspicious / Clickbait Phrases matches
        int suspiciousMatches = 0;
        for (String phrase : keywordManager.getSuspiciousKeywords()) {
            if (containsIgnoreCase(title, phrase) || containsIgnoreCase(content, phrase)) {
                score += 15;
                suspiciousMatches++;
                reasons.add("Matched suspicious phrase: \"" + phrase + "\" (+15).");
            }
        }

        // 7. Trusted / Neutral Keywords matches
        int trustedMatches = 0;
        for (String keyword : keywordManager.getTrustedKeywords()) {
            if (containsIgnoreCase(title, keyword) || containsIgnoreCase(content, keyword)) {
                score -= 10;
                trustedMatches++;
                reasons.add("Contains objective/trusted keyword: \"" + keyword + "\" (-10).");
            }
        }

        // 8. Journalist attribution
        if (!journalist.isEmpty()) {
            score -= 10;
            reasons.add("Specific journalist name is attributed: '" + journalist + "' (-10).");
        }

        // 9. Publication Date attribution
        if (!date.isEmpty()) {
            score -= 5;
            reasons.add("Publication date/timestamp provided: '" + date + "' (-5).");
        }

        // 10. References / URL verification
        if (!url.isEmpty() || content.toLowerCase().contains("http") || content.toLowerCase().contains("source:")) {
            score -= 10;
            reasons.add("Source verification link, URL, or citation is referenced (-10).");
        }

        // Clamp the final score between 0 and 100
        int finalScore = Math.max(0, Math.min(100, score));

        // Determine Prediction category
        String prediction;
        if (finalScore <= 39) {
            prediction = "Likely Real";
        } else if (finalScore <= 69) {
            prediction = "Suspicious";
        } else {
            prediction = "Likely Fake";
        }

        // Confidence calculation (scale: 50% up to 100%)
        // If score is 50, confidence is 50%. If score is 0 or 100, confidence is 100%.
        int confidence = Math.max(50, 50 + (int)(Math.abs(finalScore - 50) * 1.0));

        return new AnalysisResult(news.getId(), news, prediction, confidence, finalScore, reasons);
    }

    private boolean containsIgnoreCase(String src, String what) {
        if (src == null || src.isEmpty() || what == null || what.isEmpty()) {
            return false;
        }
        return src.toLowerCase().contains(what.toLowerCase());
    }
}
