package com.example.ai.demo.chatbot.service;

import com.example.ai.demo.chatbot.bedrock.TitanEmbeddingClient;
import com.example.ai.demo.chatbot.model.DocumentChunk;
import com.example.ai.demo.chatbot.repository.DocumentChunkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RagIndexService {

    private final ConfluenceService confluenceService;
    private final TitanEmbeddingClient titanEmbeddingClient;
    private final DocumentChunkRepository documentChunkRepository;

    public void indexPage(String pageId) {

        // Get chunks from Confluence
        List<String> chunks = confluenceService.getPageChunks(pageId);

        for (String chunk : chunks) {

            // Generate Titan embedding
            List<Double> embedding = titanEmbeddingClient.generateEmbedding(chunk);

            // Convert List<Double> to float[]
            float[] vectorArray = new float[embedding.size()];

            for (int i = 0; i < embedding.size(); i++) {
                vectorArray[i] = embedding.get(i).floatValue();
            }

            // Save to database
            DocumentChunk documentChunk = new DocumentChunk();
            documentChunk.setPageId((Long.parseLong(pageId)));
            documentChunk.setChunkText(chunk);
            documentChunk.setEmbedding(vectorArray);

            documentChunkRepository.save(documentChunk);
        }
    }
}