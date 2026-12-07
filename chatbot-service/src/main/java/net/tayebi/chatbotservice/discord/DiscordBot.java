package net.tayebi.chatbotservice.discord;

import com.zgamelogic.discord.annotations.DiscordController;
import com.zgamelogic.discord.annotations.DiscordMapping;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.tayebi.chatbotservice.controllers.BankAIAgent;

@DiscordController
public class DiscordBot {
    private BankAIAgent bankAiAgent;

    public DiscordBot(BankAIAgent bankAiAgent) {
        this.bankAiAgent = bankAiAgent;
    }

    @DiscordMapping
    private void perform(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;
        String query = event.getMessage().getContentRaw();
        String conversationId = "discord-" + event.getChannel().getId();

        String response = bankAiAgent.chat(conversationId,query);
        event.getChannel().sendMessage(response).queue();
    }
}
