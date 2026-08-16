package com.example.ai.demo.chatbot.service;
import com.example.ai.demo.chatbot.bedrock.ConfluenceClient;
import com.example.ai.demo.chatbot.dto.ConfluencePageResponse;
import com.example.ai.demo.chatbot.service.TextChunkService;
import org.jsoup.Jsoup;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConfluenceService {


    private final ConfluenceClient confluenceClient;
    private final TextChunkService textChunkService;


    public ConfluenceService(
            ConfluenceClient confluenceClient,
            TextChunkService textChunkService) {

        this.confluenceClient = confluenceClient;
        this.textChunkService = textChunkService;
    }


    public List<String> getPageChunks(String pageId) {


        ConfluencePageResponse page =
                confluenceClient.getPage(pageId);


        String html =
                page.getBody()
                        .getStorage()
                        .getValue();


        String content =
                Jsoup.parse(html)
                        .text();


        return textChunkService.splitText(content);
    }
}