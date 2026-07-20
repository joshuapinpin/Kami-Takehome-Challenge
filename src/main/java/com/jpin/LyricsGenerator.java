package com.jpin;

import com.jpin.model.Syllable;

import java.util.ArrayList;
import java.util.List;

/**
 * A class that generates all possible combinations of lyrics that add up to a given number of syllables.
 * @author jpin
 */
public class LyricsGenerator {

    /**
     * Generates all possible combinations of lyrics that add up to the given number of syllables.
     * @param numSyllables The number of syllables to generate lyrics for.
     * @return A list of strings, where each string is a combination of words that add up to the
     *  given number of syllables.
     */
    public static List<String> generateLyrics(int numSyllables) {
        // Address edge cases
        if(numSyllables == 0) return List.of("");
        if(numSyllables < 0) throw new IllegalArgumentException("Number of syllables must be non-negative");

        // #1 Create a list to hold lists of syllables
        List<List<Syllable>> syllableLists = new ArrayList<>();
        List<Syllable> curSyllableList = new ArrayList<>();

        // #2 backtrack to find all combinations of syllables that add up to numSyllables
        backtrack(syllableLists, curSyllableList, numSyllables);

        // #3 Convert that list of syllables into words
        List<String> lyrics = new ArrayList<>();
        convertSyllablesToWords(syllableLists, lyrics);
        return lyrics;
    }

    /**
     * Backtracking function to find all combinations of syllables that add up to the given number of syllables.
     * @param syllableLists A list to hold all valid combinations of syllables.
     * @param curSyllableList The current combination of syllables being explored.
     * @param syllablesLeft The number of syllables remaining to reach the target.
     */
    private static void backtrack(
            List<List<Syllable>> syllableLists,
            List<Syllable> curSyllableList,
            int syllablesLeft) {
        if(syllablesLeft <= 0) {
            if (syllablesLeft == 0) syllableLists.add(List.copyOf(curSyllableList));
            return;
        }

        // add one syllable
        curSyllableList.add(Syllable.ONE);
        backtrack(syllableLists, curSyllableList, syllablesLeft - 1);
        curSyllableList.removeLast();

        // add two syllables
        curSyllableList.add(Syllable.TWO);
        backtrack(syllableLists, curSyllableList, syllablesLeft - 2);
        curSyllableList.removeLast();
    }

    /**
     * Converts a list of lists of syllables into a list of strings, where each string is a combination of words.
     * @param syllableLists A list of lists of syllables to convert.
     * @param lyrics A list to hold the resulting strings.
     */
    private static void convertSyllablesToWords(List<List<Syllable>> syllableLists, List<String> lyrics) {
        for (List<Syllable> syllableList : syllableLists) {
            StringBuilder sb = new StringBuilder();
            for (Syllable syllable : syllableList) {
                sb.append(syllable.getWord()).append(" ");
            }
            lyrics.add(sb.toString().trim());
        }
    }
}
