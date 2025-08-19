package com.wordlebot;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent; //To utilize slash commands
import net.dv8tion.jda.api.events.message.MessageReceivedEvent; //Way to parse when a message is received
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.requests.GatewayIntent;

import java.util.HashMap;
import java.util.Map;

public class App extends ListenerAdapter {

    private static JDA jda;

    private static Map<String, UserGameState> userStates = new HashMap<>();

    public static void main(String[] args) throws Exception {
        String token = System.getenv("DISCORD_TOKEN");
        if (token == null) 
        {
            throw new IllegalStateException("DISCORD_TOKEN not set in environment!");
        }
        jda = JDABuilder.createDefault(token, GatewayIntent.GUILD_MESSAGES, GatewayIntent.MESSAGE_CONTENT)
        .addEventListeners(new App()).build();
        jda.upsertCommand("solve", "Solve a Wordle puzzle").addOption(OptionType.STRING, "guess", "The word you guessed", true).addOption(OptionType.STRING, "pattern", "The result pattern", true).queue();
        jda.upsertCommand("reset", "Reset your Wordle state").queue();
        jda.upsertCommand("repeat", "Repeat most recent data").queue();
    }

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if (event.getName().equals("solve"))
        {
            String guess = event.getOption("guess").getAsString();
            String colors = event.getOption("pattern").getAsString();
            String userIdString = event.getUser().getName();
            UserGameState state = userStates.get(userIdString);
            if (state == null)
            {
                state = new UserGameState();
                userStates.put(userIdString, state);
            }
            userStates.get(userIdString).addGuess(guess, colors);
            WordleSolver a = new WordleSolver(userIdString);
            String output = a.getSolution();
            if (output.length() < 2000)
            {
                event.reply(output).setEphemeral(true).queue();
            }
            else
            {
                event.reply("Too long for one message! Solution provided in DMs. 📨").setEphemeral(true).queue();
                int multiple = 1;
                while (2000 * multiple < output.length())
                {
                    int finalMultiple = multiple;
                    event.getUser().openPrivateChannel().queue(channel -> {channel.sendMessage(output.substring(2000*(finalMultiple-1), 2000*finalMultiple)).queue(); });
                    multiple++;
                }
                int finalMultiple = multiple;
                event.getUser().openPrivateChannel().queue(channel -> {channel.sendMessage(output.substring(2000*(finalMultiple-1))).queue(); });
            }
        }
        
        if (event.getName().equals("reset"))
        {
            userStates.put(event.getUser().getName(), new UserGameState());
            event.reply("Memory for " + event.getUser().getName() + " cleared! 🗑️").setEphemeral(true).queue();
        }

        if (event.getName().equals("repeat"))
        {
            String userIdString = event.getUser().getName();
            WordleSolver a = new WordleSolver(userIdString);
            String output = a.getSolution();
            if (output.length() < 2000)
            {
                event.reply(output).setEphemeral(true).queue();
            }
            else
            {
                event.reply("Too long for one message! Solution provided in DMs. 📨").setEphemeral(true).queue();
                int multiple = 1;
                while (2000 * multiple < output.length())
                {
                    int finalMultiple = multiple;
                    event.getUser().openPrivateChannel().queue(channel -> {channel.sendMessage(output.substring(2000*(finalMultiple-1), 2000*finalMultiple)).queue(); });
                    multiple++;
                }
                int finalMultiple = multiple;
                event.getUser().openPrivateChannel().queue(channel -> {channel.sendMessage(output.substring(2000*(finalMultiple-1))).queue(); });
            }
        }
    }

    public static void printToGeneral(String test)
    {
        TextChannel general = jda.getTextChannelById("1395588962818719848");
        general.sendMessage(test).queue();
    }

    public static UserGameState getUserState(String userId)
    {
        return userStates.get(userId);
    }
}