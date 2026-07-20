package com.jpin;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Testing the LyricsGenerator class

        assert LyricsGenerator.generateLyrics(1).equals(List.of("gang"))
                : LyricsGenerator.generateLyrics(1);

        assert LyricsGenerator.generateLyrics(2).equals(
                List.of("gang gang", "gucci"))
                : LyricsGenerator.generateLyrics(2);

        assert LyricsGenerator.generateLyrics(3).equals(
                List.of("gang gang gang", "gang gucci", "gucci gang"))
                : LyricsGenerator.generateLyrics(3);

    }
}