package org.example.test_service.config;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClientException;

import java.time.Duration;

@Configuration
public class CircuitBreakerConfiguration {

    private static final Logger logger = LoggerFactory.getLogger(CircuitBreakerConfiguration.class);

    @Bean
    public CircuitBreaker testService2CircuitBreaker() {
        CircuitBreakerConfig config = CircuitBreakerConfig.custom()
                // 5 of the last 10 calls, 50% failing → OPEN
                .slidingWindowType(CircuitBreakerConfig.SlidingWindowType.COUNT_BASED).slidingWindowSize(10).minimumNumberOfCalls(5)
                .failureRateThreshold(50)
                // stay OPEN for 10s
                .waitDurationInOpenState(Duration.ofSeconds(10))
                // allow 3 calls in HALF_OPEN
                .permittedNumberOfCallsInHalfOpenState(3)
                // record failures — covers connect/read timeouts and 4xx/5xx from RestTemplate
                .recordExceptions(RestClientException.class).build();
        CircuitBreaker circuitBreaker = CircuitBreaker.of("testService2", config);
        circuitBreaker.getEventPublisher().onStateTransition(event -> logger.info("TestService2 CircuitBreaker state changed: {}", event));
        return circuitBreaker;
    }

}
