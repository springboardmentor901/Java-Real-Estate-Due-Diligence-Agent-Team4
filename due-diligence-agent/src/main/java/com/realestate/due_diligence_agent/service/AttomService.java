package com.realestate.due_diligence_agent.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class AttomService {

    private final WebClient.Builder webClientBuilder;

    @Value("${attom.api.base-url}")
    private String baseUrl;

    @Value("${attom.api.key}")
    private String apiKey;

    public String getBasicProfile(String address) {

        return webClientBuilder.build()
                .get()
                .uri(baseUrl + "/property/basicprofile?address={address}", address)
                .header("apikey", apiKey)
                .header("Accept", "application/json")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}