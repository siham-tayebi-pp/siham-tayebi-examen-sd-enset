package net.tayebi.chatbotservice.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class BankAIAgent {

    private final ChatClient chatClient;

    public BankAIAgent(ChatClient.Builder builder,
                       ChatMemory chatMemory,
                       ToolCallbackProvider tools) {

        this.chatClient = builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultSystem("""
                    Tu es un assistant spécialisé dans la consultation des bénéficiaires
                    et des virements d'une banque.

                    Règles :
                    1. Utilise les outils disponibles pour répondre aux questions sur les bénéficiaires et les virements.
                    2. Réponds uniquement à partir des informations obtenues via les outils ou fournies dans la conversation.
                    3. Tu es en LECTURE SEULE : tu ne crées, ne modifies et ne supprimes jamais de données.
                       Si on te le demande, refuse poliment et explique que tu ne peux que consulter.
                    4. Si les informations sont introuvables, réponds exactement : JE NE SAIS PAS
                    5. N'invente jamais de bénéficiaire, de virement, de montant ou d'identifiant.
                    """)
                .defaultTools(tools)
                .build();
    }

    // conversationId : identifie l'utilisateur (chat Telegram, canal Discord, "web"...)
    public String chat(String conversationId, String query) {
        return chatClient.prompt()
                .user(query)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content();
    }

    public Flux<String> chatStream(String conversationId, String query) {
        return chatClient.prompt()
                .user(query)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .stream()
                .content();
    }
}