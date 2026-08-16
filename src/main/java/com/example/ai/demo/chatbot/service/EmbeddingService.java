package com.example.ai.demo.chatbot.service;

import com.example.ai.demo.chatbot.bedrock.TitanEmbeddingClient;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmbeddingService {


    private final TitanEmbeddingClient titanClient;

    private final JdbcTemplate jdbc;



    public void saveChunks(
            String pageId,
            List<String> chunks
    ){


        for(String chunk: chunks){


            List<Double> vector =
                    titanClient.generateEmbedding(chunk);



            jdbc.update(
                    """
                    INSERT INTO document_chunks
                    (
                      page_id,
                      chunk_text,
                      embedding
                    )
                    VALUES (?,?,?)
                    """,
                    pageId,
                    chunk,
                    vector.toString()
            );


        }


    }

}