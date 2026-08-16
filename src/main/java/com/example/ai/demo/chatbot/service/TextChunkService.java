package com.example.ai.demo.chatbot.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TextChunkService {


    public List<String> splitText(String text) {

        int chunkSize = 1500;

        List<String> chunks = new ArrayList<>();

        for (int i = 0; i < text.length(); i += chunkSize) {

            int end = Math.min(
                    text.length(),
                    i + chunkSize
            );

            chunks.add(
                    text.substring(i, end)
            );
        }

        return chunks;
    }
}
