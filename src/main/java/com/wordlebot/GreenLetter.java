package com.wordlebot;

public class GreenLetter {
    
    private char letter;
    private int position;

    public GreenLetter(char letter, int position)
    {
        this.letter = letter;
        this.position = position;
    }

    public char getLetter()
    {
        return letter;
    }

    public int getPosition()
    {
        return position;
    }
}
