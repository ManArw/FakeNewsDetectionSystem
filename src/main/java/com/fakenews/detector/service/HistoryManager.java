package com.fakenews.detector.service;

import com.fakenews.detector.model.AnalysisResult;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class HistoryManager {
    private final Map<String, AnalysisResult> results = new ConcurrentHashMap<>();

    public void addResult(AnalysisResult result) {
        if (result != null && result.getNewsId() != null) {
            results.put(result.getNewsId(), result);
        }
    }

    public List<AnalysisResult> getAllResults() {
        List<AnalysisResult> list = new ArrayList<>(results.values());
        // Sort by analysis time (latest first)
        list.sort((r1, r2) -> r2.getAnalysisTime().compareTo(r1.getAnalysisTime()));
        return list;
    }

    public AnalysisResult getResultById(String newsId) {
        if (newsId == null) {
            return null;
        }
        return results.get(newsId);
    }

    public void clearHistory() {
        results.clear();
    }

    // Statistics methods
    public int getTotalCount() {
        return results.size();
    }

    public int getFakeCount() {
        return (int) results.values().stream()
                .filter(r -> "Likely Fake".equalsIgnoreCase(r.getPrediction()))
                .count();
    }

    public int getSuspiciousCount() {
        return (int) results.values().stream()
                .filter(r -> "Suspicious".equalsIgnoreCase(r.getPrediction()))
                .count();
    }

    public int getRealCount() {
        return (int) results.values().stream()
                .filter(r -> "Likely Real".equalsIgnoreCase(r.getPrediction()))
                .count();
    }

    public double getFakeRatePercentage() {
        int total = getTotalCount();
        if (total == 0) return 0;
        return (getFakeCount() * 100.0) / total;
    }

    public double getSuspiciousRatePercentage() {
        int total = getTotalCount();
        if (total == 0) return 0;
        return (getSuspiciousCount() * 100.0) / total;
    }

    public double getRealRatePercentage() {
        int total = getTotalCount();
        if (total == 0) return 0;
        return (getRealCount() * 100.0) / total;
    }
}
