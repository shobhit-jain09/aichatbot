package com.example.ai.demo.chatbot.service;


import org.springframework.stereotype.Service;

import com.example.ai.demo.chatbot.bedrock.ClaudeClient;

import java.util.List;


@Service
public class ChatService {


    private final ClaudeClient claudeClient;

    private final ConfluenceService confluenceService;
    public ChatService(
            ClaudeClient claudeClient, ConfluenceService confluenceService
    ){
        this.claudeClient = claudeClient;
        this.confluenceService = confluenceService;
    }


    public String chat(String pageId, String question) throws Exception {


        List<String> chunks =
                confluenceService.getPageChunks(pageId);


        String context =
                String.join("\n\n", chunks);


        String prompt = """
                You are a helpful assistant.

                Answer only using the following document:

                %s


                User Question:
                %s
                """.formatted(
                context,
                question
        );


        return claudeClient.askClaude(prompt);
    }

}