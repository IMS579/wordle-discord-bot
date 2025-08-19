package com.wordlebot;
import java.util.List;
import java.util.ArrayList;

public class UserGameState {
    
    private List<String> guesses = new ArrayList<>();
    private List<String> colors = new ArrayList<>();

    public void addGuess(String guess, String colorPattern) {
        guesses.add(guess);
        colors.add(colorPattern);
    }

    public List<String> getGuesses() {
        return guesses;
    }

    public List<String> getColors() {
        return colors;
    }

    @Override
    public String toString()  //FOR TESTING ONLY
    {
        String output = "";
        for (int i = 0; i < guesses.size(); i++)
        {
            output += guesses.get(i) + " / " + colors.get(i) + "\n";
        }
        return output;
    }
}