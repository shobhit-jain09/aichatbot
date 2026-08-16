package com.example.ai.demo.chatbot.bedrock;


import com.example.ai.demo.chatbot.dto.ConfluencePageResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Base64;
import java.util.List;


@Service
public class ConfluenceClient {


    @Value("${confluence.url}")
    private String url;


    @Value("${confluence.username}")
    private String username;


    @Value("${confluence.token}")
    private String token;


    private final RestTemplate restTemplate = new RestTemplate();


    public String searchPage(String title) {


        String api =
                url +
                        "/rest/api/content/search?cql=title~\""
                        + title +
                        "\"";


        HttpHeaders headers = new HttpHeaders();


        String auth =
                username + ":" + token;


        String encoded =
                Base64.getEncoder()
                        .encodeToString(auth.getBytes());


        headers.set("Authorization",
                "Basic " + encoded);


        headers.setAccept(
                java.util.List.of(MediaType.APPLICATION_JSON)
        );


        HttpEntity<String> entity =
                new HttpEntity<>(headers);


        ResponseEntity<String> response =
                restTemplate.exchange(
                        api,
                        HttpMethod.GET,
                        entity,
                        String.class
                );


        return response.getBody();

    }

    public ConfluencePageResponse getPage(String pageId) {

        String confulentUrl = url +
                "/rest/api/content/" +
                pageId +
                "?expand=body.storage";

        HttpHeaders headers = new HttpHeaders();

        headers.setBasicAuth(username, token);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<ConfluencePageResponse> response =
                restTemplate.exchange(
                        confulentUrl,
                        HttpMethod.GET,
                        entity,
                        ConfluencePageResponse.class
                );

        return response.getBody();

    }
}