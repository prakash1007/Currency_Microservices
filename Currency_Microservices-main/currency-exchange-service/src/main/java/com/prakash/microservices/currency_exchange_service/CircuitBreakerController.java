package com.prakash.microservices.currency_exchange_service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

@RestController
public class CircuitBreakerController {

	private Logger logger = LoggerFactory.getLogger(CircuitBreakerController.class);

	@GetMapping("/result")
	//@Retry(name = "sample-api", fallbackMethod = "fallbackResult")


	@CircuitBreaker(name = "default", fallbackMethod="fallbackResult")
	@RateLimiter(name ="default")
	public String getResult() {
		logger.info("Sample Api call recieved");
		//ResponseEntity<String> responseEntity = new RestTemplate().getForEntity("http://localhost:8080/some-dummy",
		//		String.class);
		// return responseEntity.getBody();
		return "sample-api";
	}

	public String fallbackResult(org.springframework.web.client.ResourceAccessException ex) {
		logger.error("All retries failed: " + ex.getMessage());
		return "Service unavailable, fallback called";
	}
}
