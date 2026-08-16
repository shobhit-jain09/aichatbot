package com.example.ai.demo.chatbot.service;

import com.example.ai.demo.chatbot.bedrock.ClaudeClient;
import com.example.ai.demo.chatbot.model.DocumentChunk;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RagChatService {


    private final RagSearchService ragSearchService;

    private final ClaudeClient claudeClient;


    public String ask(String question) throws Exception {


        // 1. Search relevant chunks from PostgreSQL
        List<DocumentChunk> chunks =
                ragSearchService.search(question);


        // 2. Build context
        String context = chunks.stream()
                .map(DocumentChunk::getChunkText)
                .collect(Collectors.joining("\n\n"));


        // 3. Create RAG prompt
        String prompt = """
                You are a helpful assistant.
                Answer the question using only the provided context.

                Context:
                %s


                Question:
                %s


                If the answer is not available in the context,
                say "I don't have enough information".
                """.formatted(
                context,
                question
        );


        // 4. Send to Claude
        return claudeClient.askClaude(prompt);
    }
}