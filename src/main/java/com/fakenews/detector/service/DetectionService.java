package com.fakenews.detector.service;

import com.fakenews.detector.model.AnalysisResult;
import com.fakenews.detector.model.News;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DetectionService {

    private final DetectionEngine detectionEngine;
    private final SourceManager sourceManager;
    private final KeywordManager keywordManager;
    private final HistoryManager historyManager;

    public DetectionService(DetectionEngine detectionEngine, SourceManager sourceManager,
                            KeywordManager keywordManager, HistoryManager historyManager) {
        this.detectionEngine = detectionEngine;
        this.sourceManager = sourceManager;
        this.keywordManager = keywordManager;
        this.historyManager = historyManager;
    }

    /**
     * Performs a full fake-news analysis on a news item, registers it in history, and returns results.
     */
    public AnalysisResult analyzeNews(News news) {
        if (news.getId() == null || news.getId().trim().isEmpty()) {
            news.setId(UUID.randomUUID().toString());
        }
        
        // Analyze using the detection engine
        AnalysisResult result = detectionEngine.analyze(news, sourceManager, keywordManager);
        
        // Save to in-memory history log
        historyManager.addResult(result);
        
        return result;
    }

    public SourceManager getSourceManager() {
        return sourceManager;
    }

    public KeywordManager getKeywordManager() {
        return keywordManager;
    }

    public HistoryManager getHistoryManager() {
        return historyManager;
    }
}
