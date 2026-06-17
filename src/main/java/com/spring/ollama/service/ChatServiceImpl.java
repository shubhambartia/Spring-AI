package com.spring.ollama.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService {

    private final ChatClient chatClient;

    public ChatServiceImpl(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    public String chat(String query) {
        Prompt prompt = new Prompt();
        String queryStr = "As an expert in coding and programing. Always write program in java . Now reply for this question :{query}";

        var tutorials = chatClient
                .prompt()
                .user(u -> u.text(queryStr).param("query", queryStr))
                .call()
                .content();
        return tutorials;
    }

//    @Override
//    public String chatTemplate() {
//        return this.chatClient
//                .prompt()
//                .system(system ->
//                        system.text(this.systemMessage))
//                .user(user ->
//                        user.text(this.userMessage).param("concept", "Python iteration"))
//                .call()
//                .content();
//    }
}
