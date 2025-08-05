package org.example;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.requests.GatewayIntent;


public class SunTzuSenseiBot extends ListenerAdapter {
    private JDA jda;

    public static void main(String[] args) {
        String token = "";
        try {
            SunTzuSenseiBot bot = new SunTzuSenseiBot();
            JDA jda = JDABuilder.createLight(
                            token,
                            GatewayIntent.GUILD_MESSAGES,
                            GatewayIntent.MESSAGE_CONTENT
                    )
                    .addEventListeners(bot)
                    .setActivity(Activity.listening("The Art of War"))
                    .build();
            bot.setJDA(jda);
            jda.awaitReady();
            System.out.println("Bot is ready!");
        } catch (Exception e) {
            System.err.println("Bot startup failed:");
            e.printStackTrace();
        }
    }

    public void setJDA(JDA jda) {
        this.jda = jda;
    }

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        String message = event.getMessage().getContentRaw();
            String prompt = message.replace("!suntzu", "").trim();
            if (prompt.toLowerCase().contains("dan heng") || prompt.toLowerCase().contains("danheng")||prompt.toLowerCase().contains("dhil")||prompt.toLowerCase().contains("丹恒")) {
                event.getChannel().sendMessage("<@1029864842728841226>").queue();
            }
    }
}