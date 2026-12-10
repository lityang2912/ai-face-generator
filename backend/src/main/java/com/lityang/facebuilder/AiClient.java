package com.lityang.facebuilder;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class AiClient {

    private final RestClient restClient;

    public AiClient(@Value("${ai.service.url}") String baseUrl) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
    }

    public String generate(AiRequest request) {
        AiResponse response = restClient.post()
                .uri("/generate")
                .body(request)
                .retrieve()
                .body(AiResponse.class);
        return response.image();
    }
}