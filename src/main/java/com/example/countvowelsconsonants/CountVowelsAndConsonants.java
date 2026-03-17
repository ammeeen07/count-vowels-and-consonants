package com.example.countvowelsconsonants;

import java.util.Locale;

public class CountVowelsAndConsonants {

    public int[] countVowelsConsonants(String s) {
        if (s == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }

        int vowels = 0;
        int consonants = 0;
        String lower = s.toLowerCase(Locale.ROOT);

        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);

            if (Character.isLetter(ch)) {
                if (isVowel(ch)) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        return new int[] {vowels, consonants};
    }

    private boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }
}
