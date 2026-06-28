package com.fakenews.detector.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AnalysisResult {
    private String newsId;
    private News news; // Embedded reference to parent news item
    private String prediction; // Likely Real, Suspicious, Likely Fake
    private int confidence; // 0 - 100 %
    private int riskScore; // 0 - 100
    private List<String> reasons;
    private LocalDateTime analysisTime;

    // Constructors
    public AnalysisResult() {
        this.reasons = new ArrayList<>();
        this.analysisTime = LocalDateTime.now();
    }

    public AnalysisResult(String newsId, News news, String prediction, int confidence, int riskScore, List<String> reasons) {
        this.newsId = newsId;
        this.news = news;
        this.prediction = prediction;
        this.confidence = confidence;
        this.riskScore = riskScore;
        this.reasons = reasons;
        this.analysisTime = LocalDateTime.now();
    }

    // Getters and Setters
    public String getNewsId() {
        return newsId;
    }

    public void setNewsId(String newsId) {
        this.newsId = newsId;
    }

    public News getNews() {
        return news;
    }

    public void setNews(News news) {
        this.news = news;
    }

    public String getPrediction() {
        return prediction;
    }

    public void setPrediction(String prediction) {
        this.prediction = prediction;
    }

    public int getConfidence() {
        return confidence;
    }

    public void setConfidence(int confidence) {
        this.confidence = confidence;
    }

    public int getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(int riskScore) {
        this.riskScore = riskScore;
    }

    public List<String> getReasons() {
        return reasons;
    }

    public void setReasons(List<String> reasons) {
        this.reasons = reasons;
    }

    public LocalDateTime getAnalysisTime() {
        return analysisTime;
    }

    public void setAnalysisTime(LocalDateTime analysisTime) {
        this.analysisTime = analysisTime;
    }
}
