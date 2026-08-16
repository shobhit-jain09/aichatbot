package com.example.ai.demo.chatbot.bedrock;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import java.util.List;


@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClaudeResponse {

    private String model;

    private List<Content> content;


    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Content {

        private String type;

        private String text;

    }
}