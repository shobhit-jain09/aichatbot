package com.example.ai.demo.chatbot.controller;

import com.example.ai.demo.chatbot.bedrock.ConfluenceClient;
import com.example.ai.demo.chatbot.dto.ConfluencePageResponse;
import com.example.ai.demo.chatbot.service.ConfluenceService;
import org.jsoup.Jsoup;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/confluence")
public class ConfluenceTestController {


    private final ConfluenceClient client;
    private final ConfluenceService confluenceService;

    public ConfluenceTestController(
            ConfluenceClient client, ConfluenceService confluenceService) {
        this.client = client;
        this.confluenceService = confluenceService;
    }


    @GetMapping("/search")
    public String search() {

        return client.searchPage("service confluence");

    }

    @GetMapping("/{pageId}")
    public ResponseEntity<?> getPage(@PathVariable String pageId) {

        ConfluencePageResponse page = client.getPage(pageId);

        String htmlContent = page.getBody()
                .getStorage()
                .getValue();

        return ResponseEntity.ok(Jsoup.parse(htmlContent)
                .text());
    }


    @GetMapping("/{pageId}/chunks")
    public ResponseEntity<?> getChunks(
            @PathVariable String pageId) {


        return ResponseEntity.ok(
                confluenceService.getPageChunks(pageId)
        );

    }
}
