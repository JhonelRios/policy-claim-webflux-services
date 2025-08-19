package com.jhonel.claimservice;

import com.jhonel.claimservice.client.PolicyClient;
import com.jhonel.claimservice.domain.Claim;
import com.jhonel.claimservice.service.ClaimService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

import static org.mockito.Mockito.*;

@SpringBootTest
class ClaimserviceApplicationTests {
	private PolicyClient policyClient;
	private ClaimService claimService;

	@BeforeEach
	void setUp() {
		policyClient = mock(PolicyClient.class);
		claimService = new ClaimService(policyClient);
	}

	@Test
	void createClaim_shouldReturnClaim() {
		when(policyClient.policyExists("P-100")).thenReturn(Mono.just(true));

		Mono<Claim> result = claimService.create("P-100", new BigDecimal("100.00"));

		StepVerifier.create(result)
				.expectNextMatches(claim -> claim.policyId().equals("P-100")
						&& claim.amount().compareTo(new BigDecimal("100.00")) == 0)
				.verifyComplete();

		verify(policyClient, times(1)).policyExists("P-100");
	}

	@Test
	void createClaim_whenPolicyDoesNotExist_shouldError() {
		when(policyClient.policyExists(anyString())).thenReturn(Mono.just(false));

		Mono<Claim> result = claimService.create("P-999", new BigDecimal("200.00"));

		StepVerifier.create(result)
				.expectErrorMatches(throwable -> throwable instanceof IllegalArgumentException
						&& throwable.getMessage().equals("Policy not found: P-999"))
				.verify();

		verify(policyClient, times(1)).policyExists("P-999");
	}
}
