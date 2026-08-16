package com.example.ai.demo.chatbot.bedrock;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeClient;
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelRequest;
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelResponse;

import java.util.ArrayList;
import java.util.List;

@Service
public class TitanEmbeddingClient {


    private final BedrockRuntimeClient client;


    @Value("${bedrock.embedding-model-id}")
    private String modelId;



    public TitanEmbeddingClient(
            BedrockRuntimeClient client
    ){
        this.client = client;
    }



    public List<Double> generateEmbedding(String text){


        String payload =
                """
                {
                  "inputText": "%s"
                }
                """.formatted(
                        text.replace("\"","")
                );


        InvokeModelRequest request =
                InvokeModelRequest.builder()
                        .modelId(modelId)
                        .body(
                                SdkBytes.fromUtf8String(payload)
                        )
                        .contentType("application/json")
                        .accept("application/json")
                        .build();



        InvokeModelResponse response =
                client.invokeModel(request);



        String json =
                response.body()
                        .asUtf8String();



        // parse embedding array here

        return parseEmbedding(json);

    }

    private List<Double> parseEmbedding(String json) {

        try {

            ObjectMapper mapper = new ObjectMapper();

            JsonNode root = mapper.readTree(json);


            JsonNode embeddingNode = root.get("embedding");


            if (embeddingNode == null) {
                throw new RuntimeException(
                        "Embedding field missing in response: " + json
                );
            }


            List<Double> result = new ArrayList<>();

            for (JsonNode node : embeddingNode) {
                result.add(node.asDouble());
            }


            return result;


        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to parse Titan embedding response",
                    e
            );
        }
    }
}
