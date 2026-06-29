package com.example.askme;

/**
 * Finds the most frequently occurring character in a string.
 * Case-sensitive; ties are broken by first appearance in the string.
 */
public final class MaximumOccurringCharacter {

    private MaximumOccurringCharacter() {
    }

    /**
     * Returns the character that appears most often in {@code text}.
     *
     * @param text input string (ASCII letters and digits only)
     * @return the maximum occurring character
     */
    public static char findMaxOccurringChar(String text) {
        int[] frequency = new int[128];
        char result = text.charAt(0);
        int maxCount = 0;

        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            int count = ++frequency[current];

            if (count > maxCount) {
                maxCount = count;
                result = current;
            }
        }

        return result;
    }
}
