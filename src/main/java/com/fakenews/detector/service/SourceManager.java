package com.fakenews.detector.service;

import org.springframework.stereotype.Service;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SourceManager {
    private final Set<String> trustedIndianSources = ConcurrentHashMap.newKeySet();
    private final Set<String> trustedInternationalSources = ConcurrentHashMap.newKeySet();

    public SourceManager() {
        // Prepopulate Trusted Indian Sources
        trustedIndianSources.add("The Hindu");
        trustedIndianSources.add("Indian Express");
        trustedIndianSources.add("Hindustan Times");
        trustedIndianSources.add("NDTV");
        trustedIndianSources.add("India Today");
        trustedIndianSources.add("ANI");
        trustedIndianSources.add("PTI");
        trustedIndianSources.add("Deccan Herald");
        trustedIndianSources.add("Business Standard");
        trustedIndianSources.add("The Print");

        // Prepopulate Trusted International Sources
        trustedInternationalSources.add("Reuters");
        trustedInternationalSources.add("BBC");
        trustedInternationalSources.add("Associated Press");
    }

    public Set<String> getTrustedIndianSources() {
        return trustedIndianSources;
    }

    public Set<String> getTrustedInternationalSources() {
        return trustedInternationalSources;
    }

    public boolean addIndianSource(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return trustedIndianSources.add(name.trim());
    }

    public boolean removeIndianSource(String name) {
        return trustedIndianSources.remove(name);
    }

    public boolean addInternationalSource(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return trustedInternationalSources.add(name.trim());
    }

    public boolean removeInternationalSource(String name) {
        return trustedInternationalSources.remove(name);
    }

    /**
     * Checks whether a source is matched in either the Indian or International trusted list.
     */
    public boolean isTrustedSource(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        String cleanName = name.trim().toLowerCase();
        
        for (String source : trustedIndianSources) {
            if (source.toLowerCase().equals(cleanName)) {
                return true;
            }
        }
        for (String source : trustedInternationalSources) {
            if (source.toLowerCase().equals(cleanName)) {
                return true;
            }
        }
        return false;
    }
}
