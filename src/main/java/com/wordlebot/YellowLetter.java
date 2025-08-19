package com.wordlebot;

public class YellowLetter {
    
    private char letter;
    private int position;

    public YellowLetter(char letter, int position)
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
