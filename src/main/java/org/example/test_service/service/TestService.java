package org.example.test_service.service;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class TestService {

    private static final Logger log = LoggerFactory.getLogger(TestService.class);

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private CircuitBreaker testService2CircuitBreaker;

    public ResponseEntity<?> getDataFromService2(){
        try {
            String url = "http://TEST-SERVICE2/greet";
            return testService2CircuitBreaker.executeSupplier(() -> restTemplate.getForEntity(url, Map.class));
        } catch (Exception e) {
            log.error("Error calling test-service2", e);
            return ResponseEntity.status(503).body(Map.of("status", "test-service2 unavailable"));
        }
    }
}
