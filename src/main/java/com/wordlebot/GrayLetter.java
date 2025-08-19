package com.wordlebot;

public class GrayLetter {
    
    private char letter;
    private int limit = 0;
    
    public GrayLetter(char letter)
    {
        this.letter = letter;
    }

    public GrayLetter(char letter, int limit)
    {
        this.letter = letter;
        this.limit = limit;
    }

    public char getLetter()
    {
        return letter;
    }

    public int getLimit()
    {
        return limit;
    }
}
