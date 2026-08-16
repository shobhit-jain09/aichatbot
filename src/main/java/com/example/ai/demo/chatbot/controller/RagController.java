package com.example.ai.demo.chatbot.controller;

import com.example.ai.demo.chatbot.service.RagIndexService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rag")
@RequiredArgsConstructor
public class RagController {


    private final RagIndexService ragIndexService;


    @PostMapping("/index/{pageId}")
    public String indexPage(
            @PathVariable String pageId
    ) {

        ragIndexService.indexPage(pageId);

        return "Page indexed successfully : " + pageId;
    }
}