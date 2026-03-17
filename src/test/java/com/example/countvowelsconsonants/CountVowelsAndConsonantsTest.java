package com.example.countvowelsconsonants;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CountVowelsAndConsonantsTest {

    private final CountVowelsAndConsonants counter = new CountVowelsAndConsonants();

    @Test
    void countsVowelsAndConsonantsForSentence() {
        assertArrayEquals(new int[] {3, 7}, counter.countVowelsConsonants("Hello World"));
    }

    @Test
    void ignoresDigitsSpacesAndSymbols() {
        assertArrayEquals(new int[] {1, 2}, counter.countVowelsConsonants("A1b! c?"));
    }

    @Test
    void returnsZeroCountsForEmptyString() {
        assertArrayEquals(new int[] {0, 0}, counter.countVowelsConsonants(""));
    }

    @Test
    void countsMixedCaseInputCorrectly() {
        assertArrayEquals(new int[] {5, 5}, counter.countVowelsConsonants("AeIoUbCdFg"));
    }

    @Test
    void throwsExceptionForNullInput() {
        assertThrows(IllegalArgumentException.class, () -> counter.countVowelsConsonants(null));
    }
}
