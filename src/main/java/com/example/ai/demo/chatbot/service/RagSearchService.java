package com.example.ai.demo.chatbot.service;

import com.example.ai.demo.chatbot.bedrock.TitanEmbeddingClient;
import com.example.ai.demo.chatbot.model.DocumentChunk;
import com.example.ai.demo.chatbot.repository.DocumentChunkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RagSearchService {


    private final TitanEmbeddingClient titanEmbeddingClient;

    private final DocumentChunkRepository documentChunkRepository;


    public List<DocumentChunk> search(String question) {


        // Generate embedding for question
        List<Double> embedding =
                titanEmbeddingClient.generateEmbedding(question);


        String vector = embedding.toString();


        // Find similar documents
        return documentChunkRepository.findSimilarChunks(
                vector,
                5
        );
    }
}