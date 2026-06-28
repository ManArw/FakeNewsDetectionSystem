package com.fakenews.detector.model;

import java.time.LocalDateTime;

public class News {
    private String id;
    private String title;
    private String content;
    private String url;
    private String trustedSource;
    private String journalistName;
    private String publicationDate;
    private LocalDateTime submissionTime;

    // Default Constructor
    public News() {
        this.submissionTime = LocalDateTime.now();
    }

    // Parametrized Constructor
    public News(String id, String title, String content, String url, String trustedSource, String journalistName, String publicationDate) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.url = url;
        this.trustedSource = trustedSource;
        this.journalistName = journalistName;
        this.publicationDate = publicationDate;
        this.submissionTime = LocalDateTime.now();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTrustedSource() {
        return trustedSource;
    }

    public void setTrustedSource(String trustedSource) {
        this.trustedSource = trustedSource;
    }

    public String getJournalistName() {
        return journalistName;
    }

    public void setJournalistName(String journalistName) {
        this.journalistName = journalistName;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(String publicationDate) {
        this.publicationDate = publicationDate;
    }

    public LocalDateTime getSubmissionTime() {
        return submissionTime;
    }

    public void setSubmissionTime(LocalDateTime submissionTime) {
        this.submissionTime = submissionTime;
    }
}
