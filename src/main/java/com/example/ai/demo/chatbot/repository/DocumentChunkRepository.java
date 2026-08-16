package com.example.ai.demo.chatbot.repository;

import com.example.ai.demo.chatbot.model.DocumentChunk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface DocumentChunkRepository
        extends JpaRepository<DocumentChunk, Long> {


    List<DocumentChunk> findByPageId(Long pageId);

    @Query(value = """
        SELECT *
        FROM document_chunks
        ORDER BY embedding <-> CAST(:embedding AS vector)
        LIMIT :limit
        """, nativeQuery = true)
    List<DocumentChunk> findSimilarChunks(
            @Param("embedding") String embedding,
            @Param("limit") int limit
    );

}