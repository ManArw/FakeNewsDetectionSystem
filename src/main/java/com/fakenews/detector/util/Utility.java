package com.fakenews.detector.util;

public class Utility {

    /**
     * Checks if a string is written in ALL CAPS.
     * Considers only alphabetic characters, requiring at least one letter.
     */
    public static boolean isAllCaps(String text) {
        if (text == null || text.trim().isEmpty()) {
            return false;
        }
        String lettersOnly = text.replaceAll("[^a-zA-Z]", "");
        if (lettersOnly.isEmpty()) {
            return false;
        }
        return lettersOnly.toUpperCase().equals(lettersOnly);
    }

    /**
     * Counts the occurrences of exclamation marks in a string.
     */
    public static int countExclamations(String text) {
        if (text == null) {
            return 0;
        }
        int count = 0;
        for (char c : text.toCharArray()) {
            if (c == '!') {
                count++;
            }
        }
        return count;
    }

    /**
     * Checks if the text has repeated punctuation like !!, ???, or ...
     */
    public static boolean hasRepeatedPunctuation(String text) {
        if (text == null) {
            return false;
        }
        return text.contains("!!") || text.contains("??") || text.contains("...") || text.contains("?!");
    }

    /**
     * Counts the total number of emojis present in a string.
     */
    public static int countEmojis(String text) {
        if (text == null) {
            return 0;
        }
        int count = 0;
        int len = text.length();
        for (int i = 0; i < len; ) {
            int codePoint = text.codePointAt(i);
            if (isEmoji(codePoint)) {
                count++;
            }
            i += Character.charCount(codePoint);
        }
        return count;
    }

    /**
     * Checks if a code point belongs to standard emoji blocks.
     */
    private static boolean isEmoji(int codePoint) {
        return (codePoint >= 0x1F600 && codePoint <= 0x1F64F) // Emoticons
            || (codePoint >= 0x1F300 && codePoint <= 0x1F5FF) // Misc Symbols and Pictographs
            || (codePoint >= 0x1F680 && codePoint <= 0x1F6FF) // Transport and Map Symbols
            || (codePoint >= 0x1F1E6 && codePoint <= 0x1F1FF) // Flags (Regional Indicator Symbols)
            || (codePoint >= 0x2600 && codePoint <= 0x26FF)   // Misc Symbols
            || (codePoint >= 0x2700 && codePoint <= 0x27BF)   // Dingbats
            || (codePoint >= 0x1F900 && codePoint <= 0x1F9FF); // Supplemental Symbols and Pictographs
    }
}
