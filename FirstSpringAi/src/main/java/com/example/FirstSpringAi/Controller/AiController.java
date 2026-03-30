package com.example.FirstSpringAi.Controller;

import com.example.FirstSpringAi.AiModelConfig.GeminiConfig;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class AiController {

    @Autowired
    private ChatClient genAiChatClient;

    @GetMapping("/test")
    public static String basicResponse () {
        return "Hello :)";
    }

    @GetMapping("/aiBot")
    public ResponseEntity<String>  getAnswer(@RequestParam(value = "Question") String question) {
        String response = this.genAiChatClient.prompt(question).call().content();
        System.out.println("chatResponse > "+this.genAiChatClient.prompt(question).call().chatResponse());
        System.out.println("chatClientResponse > "+this.genAiChatClient.prompt(question).call().chatClientResponse());
        return ResponseEntity.ok(response);
    }
}
