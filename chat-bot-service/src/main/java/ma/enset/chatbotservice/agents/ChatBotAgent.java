package ma.enset.chatbotservice.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Component;

@Component
public class ChatBotAgent {
    private final ChatClient chatClient;

    public ChatBotAgent(ChatClient.Builder builder, ToolCallbackProvider toolCallbackProvider) {
        this.chatClient = builder
                .defaultSystem("""
                        Tu es l'assistant d'une banque. Tu aides le client a consulter ses beneficiaires et ses virements.
                        Utilise uniquement les outils fournis pour obtenir les donnees. Les montants sont en DH.
                        Reponds en francais.
                        """)
                .defaultToolCallbacks(toolCallbackProvider)
                .build();
    }

    public String chat(String query) {
        return chatClient.prompt()
                .user(query)
                .call()
                .content();
    }
}
