package com.example.ai.demo.chatbot.model;

import jakarta.persistence.*;
import org.hibernate.annotations.Array;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "document_chunks")
public class DocumentChunk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String chunkText;

    @JdbcTypeCode(SqlTypes.VECTOR)
    @Array(length = 1536)
    private float[] embedding;

    @Column(name = "page_id")
    private Long pageId;

    public Long getId() {
        return id;
    }

    public String getChunkText() {
        return chunkText;
    }

    public float[] getEmbedding() {
        return embedding;
    }

    public Long getPageId() {
        return pageId;
    }

    public void setChunkText(String chunkText) {
        this.chunkText = chunkText;
    }

    public void setEmbedding(float[] embedding) {
        this.embedding = embedding;
    }

    public void setPageId(Long pageId) {
        this.pageId = pageId;
    }
}