package com.example.ai.demo.chatbot.controller;


import com.example.ai.demo.chatbot.service.RagChatService;
import org.springframework.web.bind.annotation.*;

import com.example.ai.demo.chatbot.dto.*;
import com.example.ai.demo.chatbot.service.ChatService;


@RestController
@RequestMapping("/api")
public class ChatController {


    private final ChatService chatService;

    private final RagChatService ragChatService;


    public ChatController(
            ChatService chatService, RagChatService ragChatService
    ) {
        this.chatService = chatService;
        this.ragChatService = ragChatService;
    }


   /* @PostMapping("/chat")
    public ChatResponse chat(
            @RequestBody ChatRequest request
    ) throws Exception {


        String response =
                chatService.chat(
                        request.pageId(),request.question()
                );


        return new ChatResponse(response);

    }*/

    @PostMapping("/chat")
    public String chat(
            @RequestBody ChatRequest request
    ) throws Exception {

        return ragChatService.ask(
                request.question()
        );
    }

}