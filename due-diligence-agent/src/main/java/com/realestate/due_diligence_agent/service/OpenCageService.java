package com.realestate.due_diligence_agent.service;

import com.realestate.due_diligence_agent.dto.AddressValidationResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class OpenCageService {

    private final WebClient webClient;

    @Value("${opencage.api.key}")
    private String apiKey;

    public OpenCageService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl("https://api.opencagedata.com")
                .build();
    }

    public AddressValidationResponse validateAddress(String address) {

        OpenCageResponse response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/geocode/v1/json")
                        .queryParam("q", address)
                        .queryParam("key", apiKey)
                        .queryParam("limit", 1)
                        .build())
                .retrieve()
                .bodyToMono(OpenCageResponse.class)
                .block();

        if (response == null ||
                response.getResults() == null ||
                response.getResults().isEmpty()) {

            throw new RuntimeException("Address could not be found");
        }

        OpenCageResult result = response.getResults().get(0);

        return new AddressValidationResponse(
                result.getFormatted(),
                result.getGeometry().getLat(),
                result.getGeometry().getLng()
        );
    }

    // Response classes for OpenCage JSON
    public static class OpenCageResponse {

        private java.util.List<OpenCageResult> results;

        public java.util.List<OpenCageResult> getResults() {
            return results;
        }

        public void setResults(java.util.List<OpenCageResult> results) {
            this.results = results;
        }
    }

    public static class OpenCageResult {

        private String formatted;
        private Geometry geometry;

        public String getFormatted() {
            return formatted;
        }

        public void setFormatted(String formatted) {
            this.formatted = formatted;
        }

        public Geometry getGeometry() {
            return geometry;
        }

        public void setGeometry(Geometry geometry) {
            this.geometry = geometry;
        }
    }

    public static class Geometry {

        private Double lat;
        private Double lng;

        public Double getLat() {
            return lat;
        }

        public void setLat(Double lat) {
            this.lat = lat;
        }

        public Double getLng() {
            return lng;
        }

        public void setLng(Double lng) {
            this.lng = lng;
        }
    }
}