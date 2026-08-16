package com.example.ai.demo.chatbot.bedrock;


import org.springframework.stereotype.Service;

import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeClient;
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelRequest;
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;


@Service
public class ClaudeClient {


    private final BedrockRuntimeClient client;

    private final ObjectMapper mapper =
            new ObjectMapper();


    public ClaudeClient(BedrockRuntimeClient client) {

        this.client = client;

    }


    public String askClaude(String question)
            throws Exception {


        String body = mapper.writeValueAsString(
                Map.of(
                        "anthropic_version",
                        "bedrock-2023-05-31",

                        "max_tokens",
                        500,

                        "messages",
                        new Object[]{
                                Map.of(
                                        "role",
                                        "user",

                                        "content",
                                        new Object[]{
                                                Map.of(
                                                        "type",
                                                        "text",
                                                        "text",
                                                        question
                                                )
                                        }
                                )
                        }
                )
        );


        InvokeModelRequest request =
                InvokeModelRequest.builder()

                        .modelId(
                                "us.anthropic.claude-sonnet-4-20250514-v1:0"
                        )

                        .contentType(
                                "application/json"
                        )

                        .accept(
                                "application/json"
                        )

                        .body(
                                SdkBytes.fromUtf8String(body)
                        )

                        .build();



        InvokeModelResponse response =
                client.invokeModel(request);


        String json =
                response.body()
                        .asUtf8String();


        ObjectMapper mapper =
                new ObjectMapper();


        ClaudeResponse claudeResponse =
                mapper.readValue(
                        json,
                        ClaudeResponse.class
                );


        return claudeResponse
                .getContent()
                .get(0)
                .getText();

    }

}