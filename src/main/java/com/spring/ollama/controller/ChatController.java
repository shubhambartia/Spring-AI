package com.spring.ollama.controller;

import com.spring.ollama.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    private ChatService chatService;

    public ChatController(ChatClient.Builder builder, ChatService chatService) {
        this.chatClient = builder.build();
        this.chatService = chatService;
    }

    @GetMapping(value = "/chat", produces = "text/plain")
    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String query) {
        String responseContent = this.chatClient.prompt(query).call().content();
        return ResponseEntity.ok(responseContent);
    }

    @GetMapping(value = "/chatEntity", produces = "text/plain")
    public ResponseEntity<String> chatEntity(@RequestParam(value = "q", required = true) String query) {
        String responseContent = this.chatService.chat(query);
        return ResponseEntity.ok(responseContent);
    }
}
