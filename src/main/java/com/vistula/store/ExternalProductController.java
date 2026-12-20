package com.vistula.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/api/external/products")
@CrossOrigin(origins = "*")
public class ExternalProductController {

    private final RestClient restClient;

    public ExternalProductController(@Value("${partner.api.url}") String partnerApiUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(partnerApiUrl)
                .build();
    }

    @GetMapping
    public ResponseEntity<String> getPartnerProducts() {
        try {
            String body = restClient.get()
                    .retrieve()
                    .body(String.class);
            return ResponseEntity.ok(body);
        } catch (Exception e) {
            return ResponseEntity.status(502)
                    .body("{\"error\":\"Could not reach partner API: " + e.getMessage() + "\"}");
        }
    }
}