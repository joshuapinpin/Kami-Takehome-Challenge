package com.jpin.model;

/**
 * An enum representing the syllables that can be used to generate lyrics.
 * Each syllable has a corresponding word associated with it.
 * @author jpin
 */
public enum Syllable {
    ONE("gang"),
    TWO("gucci");

    private String word;

    Syllable(String word) {
        this.word = word;
    }

    public String getWord() {
        return word;
    }
}
