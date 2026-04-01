package com.seed.paymentservice.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "BANK-SERVICE")
public interface BankClient {

	@GetMapping("/process")
	@CircuitBreaker(name = "bankServiceCB", fallbackMethod = "fallbackPayment")
	String callBank();

	default String fallbackPayment(Throwable t) {
		return "Bank service unavailable, please try later.";
	}
}