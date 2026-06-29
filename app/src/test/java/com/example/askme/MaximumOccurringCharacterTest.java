package com.example.askme;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MaximumOccurringCharacterTest {

    @Test
    public void example1_mostFrequentDigit() {
        assertEquals('4', MaximumOccurringCharacter.findMaxOccurringChar("1223334444"));
    }

    @Test
    public void example2_tieBreakByFirstAppearance() {
        assertEquals('a', MaximumOccurringCharacter.findMaxOccurringChar("abcABCabc"));
    }

    @Test
    public void caseSensitive() {
        assertEquals('A', MaximumOccurringCharacter.findMaxOccurringChar("aaaAAA"));
    }

    @Test
    public void singleDominantCharacter() {
        assertEquals('z', MaximumOccurringCharacter.findMaxOccurringChar("zzzzzzzzzz"));
    }
}
