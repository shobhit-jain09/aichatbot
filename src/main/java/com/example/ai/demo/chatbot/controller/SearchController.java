package com.example.ai.demo.chatbot.controller;

import com.example.ai.demo.chatbot.model.DocumentChunk;
import com.example.ai.demo.chatbot.service.RagSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/search")
@RequiredArgsConstructor
public class SearchController {


    private final RagSearchService ragSearchService;

    @GetMapping
    public List<DocumentChunk> search(
            @RequestParam String question
    ){

        return ragSearchService.search(question);

    }
}