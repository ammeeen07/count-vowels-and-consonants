# Count Vowels and Consonants in a String

## Problem Description
Given a string `s`, count how many alphabetic characters are vowels and how many are consonants.

Only letters should be counted:
- Vowels: `a`, `e`, `i`, `o`, `u`
- Consonants: all other English letters

Method signature:

```java
public int[] countVowelsConsonants(String s)
```

## Example Input / Output
**Input:** `"Hello World"`  
**Output:** `Vowels = 3, Consonants = 7`

## Approach Explanation (Character Classification Technique)
This solution uses direct character classification while scanning the string once.

- Convert the input to lowercase so vowel comparison is uniform.
- Use `Character.isLetter()` to ignore spaces, digits, and symbols.
- Check whether each letter is one of the five vowels.
- If it is not a vowel, count it as a consonant.

This keeps the logic simple, readable, and interview-friendly.

## Algorithm Steps
1. Validate input as needed (`null` handling depends on project convention).
2. Initialize `vowels = 0` and `consonants = 0`.
3. Convert the string to lowercase.
4. Traverse the string character by character.
5. For each character, check whether it is a letter using `Character.isLetter()`.
6. If it is a vowel (`a`, `e`, `i`, `o`, `u`), increment `vowels`.
7. Otherwise, increment `consonants`.
8. Return the result as `new int[] {vowels, consonants}`.

## Code Implementation
```java
public int[] countVowelsConsonants(String s) {
    if (s == null) {
        throw new IllegalArgumentException("Input string cannot be null");
    }

    int vowels = 0;
    int consonants = 0;
    String lower = s.toLowerCase();

    for (int i = 0; i < lower.length(); i++) {
        char ch = lower.charAt(i);

        if (Character.isLetter(ch)) {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            } else {
                consonants++;
            }
        }
    }

    return new int[] {vowels, consonants};
}
```

## Time & Space Complexity
- **Time Complexity:** `O(n)` where `n` is the length of the string.
- **Space Complexity:** `O(1)` because only fixed counters are used.

## Edge Cases Considered
- `null` input -> throw `IllegalArgumentException`
- Empty string `""` -> returns `[0, 0]`
- String with only spaces -> returns `[0, 0]`
- Digits and symbols -> ignored
- Mixed case input -> handled by lowercase conversion
- Input containing only vowels or only consonants

## Follow-up Discussion

### How would you handle Unicode characters?
`Character.isLetter()` already supports many Unicode letters, but the vowel check shown here only works for basic English vowels. For broader language support, define vowels using a Unicode-aware set or language-specific normalization rules.

### What if digits and special characters should also be counted?
Add extra counters such as `digits` and `specialCharacters`. Use `Character.isDigit(ch)` for digits, and treat non-letter, non-digit characters as special characters.

### How would you return results using a custom object instead of array?
Create a small result class such as:

```java
public class LetterCount {
    private final int vowels;
    private final int consonants;

    public LetterCount(int vowels, int consonants) {
        this.vowels = vowels;
        this.consonants = consonants;
    }

    public int getVowels() {
        return vowels;
    }

    public int getConsonants() {
        return consonants;
    }
}
```

Then return `new LetterCount(vowels, consonants);` instead of an `int[]`.

### How would you make the function case-sensitive?
Remove the `toLowerCase()` conversion and explicitly check both uppercase and lowercase vowels, or compare using a case-sensitive lookup set.

## How to Build and Run (Maven Commands)
Run from the project root:

```bash
mvn clean compile
mvn test
```

If an executable main class is added later:

```bash
mvn exec:java -Dexec.mainClass="com.example.CountVowelsConsonants"
```

## Project Structure Overview
Typical Maven layout:

```text
count-vowels-and-consonants/
├── pom.xml
├── README.md
└── src
    ├── main
    │   └── java
    │       └── ... (solution classes)
    └── test
        └── java
            └── ... (unit tests)
```

> Note: This README documents the problem and solution approach only. Java implementation and test files are not generated here.
