package com.jhonel.claimservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
public class ClaimserviceApplication {
	@Bean
	WebClient webClient(WebClient.Builder webClientBuilder) {
		return webClientBuilder.build();
	}

	public static void main(String[] args) {
		SpringApplication.run(ClaimserviceApplication.class, args);
	}

}
