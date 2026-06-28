package com.fakenews.detector.service;

import org.springframework.stereotype.Service;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class KeywordManager {
    private final Set<String> suspiciousKeywords = ConcurrentHashMap.newKeySet();
    private final Set<String> trustedKeywords = ConcurrentHashMap.newKeySet();

    public KeywordManager() {
        // Prepopulate Suspicious Phrases
        suspiciousKeywords.add("Breaking!!");
        suspiciousKeywords.add("100% True");
        suspiciousKeywords.add("Forward Immediately");
        suspiciousKeywords.add("Share Before Deleted");
        suspiciousKeywords.add("Government Hiding This");
        suspiciousKeywords.add("Doctors Hate This");
        suspiciousKeywords.add("Miracle Cure");
        suspiciousKeywords.add("You Won't Believe");
        suspiciousKeywords.add("Secret Formula");
        suspiciousKeywords.add("Exclusive Leak");

        // Prepopulate Trusted/Neutral Keywords
        trustedKeywords.add("according to");
        trustedKeywords.add("officially");
        trustedKeywords.add("reported");
        trustedKeywords.add("spokesperson");
        trustedKeywords.add("statement");
        trustedKeywords.add("confirmed by");
        trustedKeywords.add("verified");
        trustedKeywords.add("scientific study");
        trustedKeywords.add("representative");
    }

    public Set<String> getSuspiciousKeywords() {
        return suspiciousKeywords;
    }

    public Set<String> getTrustedKeywords() {
        return trustedKeywords;
    }

    public boolean addSuspiciousKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return false;
        }
        return suspiciousKeywords.add(keyword.trim());
    }

    public boolean removeSuspiciousKeyword(String keyword) {
        return suspiciousKeywords.remove(keyword);
    }

    public boolean addTrustedKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return false;
        }
        return trustedKeywords.add(keyword.trim());
    }

    public boolean removeTrustedKeyword(String keyword) {
        return trustedKeywords.remove(keyword);
    }
}
