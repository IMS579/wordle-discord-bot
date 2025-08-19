package com.wordlebot;

import java.util.Scanner;

public class WordleSolver
{
    private String[] list = new String[6000];
    private GrayLetter[] gray = new GrayLetter[500];
    private GreenLetter[] green = new GreenLetter[500];
    private YellowLetter[] yellow = new YellowLetter[500];
    private int graycount = 0;
    private int greencount = 0;
    private int yellowcount = 0;
    private int count = 0;
    private String finalOutput = "";
    private UserGameState currentGameState;
    
    public WordleSolver(String userId)
    {
        wordInput();
        getUserData(userId);
    }

    public void getUserData(String userId)
    {
        currentGameState = App.getUserState(userId);
        for (int i = 0; i < currentGameState.getGuesses().size(); i++)
        {
            inputInfo(currentGameState.getGuesses().get(i) + " " + currentGameState.getColors().get(i));
        }
        createOutput();
    }

    public String getSolution()
    {
        return finalOutput;
    }

    public void wordInput()
    {
        Scanner reader = new Scanner(getClass().getResourceAsStream("/com/wordlebot/WordleWordList.dat"));
        reader.useDelimiter(",|\n|\r\n");
        while (reader.hasNext())
        {
            list[count++] = reader.next();
        }
        reader.close();
    }

    public void inputInfo(String information)
    {
        for (int i = 6; i <= 10; i++)
        {
            switch (information.charAt(i))
            {
                case 'g':
                    int limiter = 0;
                    for (int t = 6; t <= 10; t++)
                    {
                        if (information.charAt(i - 6) == information.charAt(t - 6))
                        {
                            if (information.charAt(t) == 'y' || information.charAt(t) == 'c')
                            {
                                limiter++;
                            }
                        }
                    }
                    if (limiter == 0)
                        gray[graycount++] = new GrayLetter(information.charAt(i - 6));
                    else
                    {
                        boolean added = false;
                        for (int g = 0; g < graycount; g++)
                        {
                            if (gray[g].getLetter() == information.charAt(i - 6))
                            {
                                if (limiter > gray[g].getLimit())
                                {
                                    gray[g] = new GrayLetter(information.charAt(i - 6), limiter);
                                    added = true;
                                }
                            }
                        }
                        if (added == false)
                        {
                            gray[graycount++] = new GrayLetter(information.charAt(i - 6), limiter);
                        }
                    }  
                    break;

                case 'y':
                    yellow[yellowcount++] = new YellowLetter(information.charAt(i - 6), (i - 6));
                    break;

                case 'c':
                    green[greencount++] = new GreenLetter(information.charAt(i - 6), (i - 6));
                    break;
            }
        }
        updateList();
    }

    public void updateList()
    {
        String[] oldList = list.clone();
        int oldCount = count;
        list = new String[3000];
        boolean add = true;
        count = 0;
        for (int i = 0; i < oldCount; i++)
        {
            add = true;
            if (add == true)
            {
                for (int g = 0; g < graycount; g++)
                {
                    String indexes = contains(oldList[i], gray[g].getLetter());
                    if (indexes.equals("-1") == false)
                    {
                        if (gray[g].getLimit() != 0)
                        {
                            if ((indexes).length() <= gray[g].getLimit())
                            {

                            }
                            else
                            {
                                add = false;
                            }
                        }
                        else
                        {
                            add = false;
                        }
                    }
                        
                }
            }
            if (add == true)
            {
                for (int c = 0; c < greencount; c++)
                {
                    if (contains(contains(oldList[i], green[c].getLetter()), green[c].getPosition()) == false)
                        add = false;
                }
            }
            if (add == true)
            {
                for (int y = 0; y < yellowcount; y++)
                {
                    if (contains(oldList[i], yellow[y].getLetter()).equals("-1"))
                        add = false;
                    if (contains(contains(oldList[i], yellow[y].getLetter()), yellow[y].getPosition()))
                        add = false;
                }
            }
            if (add == true)
            {
                list[count++] = oldList[i];
            }
        }
    }

    public void createOutput()
    {
        finalOutput += "GUESS " + currentGameState.getGuesses().size() + "\n\n";
        finalOutput += "📄🟡   **Possible Words:**\n---------------------------\n";
        int times = 0;
        for (int i = 0; i < count; i++)
        {
            if (times == 5)
            {
                finalOutput += list[i] + "\n";
                times = 0;
            }
            else
            {
                finalOutput += list[i] + " ";
                times++;
            }
        }
        finalOutput += "\n";
        int bestLength = count / 4;
        if (bestLength == 0)
            bestLength = 1;
        String[] bestList = new String[bestLength];
        for (int t = 0; t < bestLength; t++)
        {
            String bestWord = "";
            int bestScore = 1000;
            for (int i = 0; i < count; i++)
            {
                int score = 0;
                for (int a = 0; a < list[i].length(); a++)
                {
                    char letter = list[i].charAt(a);
                    switch (letter)
                    {
                        case 'a':
                            score += 3;
                            break;
                        
                        case 'b':
                            score += 20;
                            break;
                        
                        case 'c':
                            score += 13;
                            break;

                        case 'd':
                            score += 10;
                            break;
                        
                        case 'e':
                            score += 1;
                            break;
                        
                        case 'f':
                            score += 16;
                            break;

                        case 'g':
                            score += 18;
                            break;
                        
                        case 'h':
                            score += 8;
                            break;
                        
                        case 'i':
                            score += 5;
                            break;

                        case 'j':
                            score += 24;
                            break;
                        
                        case 'k':
                            score += 22;
                            break;
                        
                        case 'l':
                            score += 11;
                            break;

                        case 'm':
                            score += 15;
                            break;
                        
                        case 'n':
                            score += 6;
                            break;
                        
                        case 'o':
                            score += 4;
                            break;

                        case 'p':
                            score += 19;
                            break;
                        
                        case 'q':
                            score += 25;
                            break;
                        
                        case 'r':
                            score += 9;
                            break;

                        case 's':
                            score += 7;
                            break;
                        
                        case 't':
                            score += 2;
                            break;
                        
                        case 'u':
                            score += 12;
                            break;

                        case 'v':
                            score += 21;
                            break;
                        
                        case 'w':
                            score += 14;
                            break;
                        
                        case 'x':
                            score += 23;
                            break;

                        case 'y':
                            score += 17;
                            break;
                        
                        case 'z':
                            score += 26;
                            break;
                    }
                    if (contains(list[i], letter).length() > 1)
                        score += 10;
                }
                if (score < bestScore)
                {
                    boolean add = true;
                    for (int s = 0; s < t; s++)
                    {
                        if (bestList[s].equals(list[i]))
                        {
                            add = false;
                        }
                    }
                    if (add)
                    {
                        bestScore = score;
                        bestWord = list[i];
                    }
                }
            }
            bestList[t] = bestWord;
        }
        finalOutput += "\n⭐🟢   **Probable Words**\n---------------------------\n";
        times = 0;
        for (int o = 0; o < bestList.length; o++)
        {
            if (times == 5)
            {
                finalOutput += bestList[o] + "\n";
                times = 0;
            }
            else
            {
                finalOutput += bestList[o] + " ";
                times++;
            }
        }
        finalOutput += "\n";
    }

    public String contains(String word, char letter)
    {
        String indexes = "";
        for (int l = 0; l < word.length(); l++)
        {
            if (word.charAt(l) == letter)
                indexes += l;
        }
        if (indexes != "")
            return indexes;
        else
            return "-1";
    }

    public boolean contains(String indexes, int number)
    {
        if (indexes.equals("-1"))
            return false;
        for (int i = 0; i < indexes.length(); i++)
        {
            if (Integer.parseInt("" + indexes.charAt(i)) == number)
                return true;
        }
        return false;
    }
}