package com.example.apod.service;

import com.example.apod.model.ApodResponse;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

@Service
public class NasaApodService {

    private final WebClient webClient;
    private final String apiKey;
    private final String apodUrl;

    public NasaApodService(@Value("${nasa.apod-url}") String apodUrl,
                           @Value("${nasa.api-key:DEMO_KEY}") String apiKey,
                           WebClient.Builder webClientBuilder) {
        this.apodUrl = apodUrl;
        this.apiKey = apiKey;
        this.webClient = webClientBuilder.baseUrl(apodUrl).build();
    }

    @Cacheable(value = "apod", key = "'today'")
    public ApodResponse getToday() {
        return fetch(Map.of("api_key", apiKey));
    }

    @Cacheable(value = "apod", key = "#date.toString()")
    public ApodResponse getByDate(LocalDate date) {
        return fetch(Map.of("api_key", apiKey, "date", date.toString()));
    }

    @Cacheable(value = "apod", key = "'range:' + #start.toString() + '-' + #end.toString()")
    public List<ApodResponse> getRange(LocalDate start, LocalDate end) {
        ApodResponse[] arr = fetchArray(Map.of("api_key", apiKey, "start_date", start.toString(), "end_date", end.toString()));
        return List.of(arr);
    }

    @Cacheable(value = "apod", key = "'recent:' + #count")
    public List<ApodResponse> getRecent(int count) {
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(Math.max(0, count - 1));
        ApodResponse[] arr = fetchArray(Map.of("api_key", apiKey, "start_date", start.toString(), "end_date", end.toString()));
        return List.of(arr);
    }

    private ApodResponse fetch(Map<String, String> params) {
        try {
            Mono<ApodResponse> mono = webClient.get()
                    .uri(uriBuilder -> {
                        uriBuilder.path("");
                        params.forEach(uriBuilder::queryParam);
                        return uriBuilder.build();
                    })
                    .retrieve()
                    .onStatus(HttpStatus::isError, clientResponse -> Mono.error(new ResponseStatusException(HttpStatus.BAD_GATEWAY, "NASA API error")))
                    .bodyToMono(ApodResponse.class);
            return mono.block();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Error fetching APOD: " + e.getMessage(), e);
        }
    }

    private ApodResponse[] fetchArray(Map<String, String> params) {
        try {
            Mono<ApodResponse[]> mono = webClient.get()
                    .uri(uriBuilder -> {
                        uriBuilder.path("");
                        params.forEach(uriBuilder::queryParam);
                        return uriBuilder.build();
                    })
                    .retrieve()
                    .onStatus(HttpStatus::isError, clientResponse -> Mono.error(new ResponseStatusException(HttpStatus.BAD_GATEWAY, "NASA API error")))
                    .bodyToMono(ApodResponse[].class);
            return mono.block();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Error fetching APODs: " + e.getMessage(), e);
        }
    }
}
