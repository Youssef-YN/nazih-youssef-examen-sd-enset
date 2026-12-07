package ma.enset.chatbotservice.web;

import ma.enset.chatbotservice.agents.ChatBotAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatBotController {
    private final ChatBotAgent chatBotAgent;

    public ChatBotController(ChatBotAgent chatBotAgent) {
        this.chatBotAgent = chatBotAgent;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String query) {
        return chatBotAgent.chat(query);
    }
}
